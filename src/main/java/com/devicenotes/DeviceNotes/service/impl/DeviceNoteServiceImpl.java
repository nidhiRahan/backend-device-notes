package com.devicenotes.DeviceNotes.service.impl;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.devicenotes.DeviceNotes.entity.DeviceNote;
import com.devicenotes.DeviceNotes.entity.dto.CreateNoteRequest;
import com.devicenotes.DeviceNotes.entity.dto.DeviceNoteResponse;
import com.devicenotes.DeviceNotes.repository.DeviceNoteRepository;
import com.devicenotes.DeviceNotes.services.DeviceNoteService;

@Service
public class DeviceNoteServiceImpl implements DeviceNoteService {

	private final DeviceNoteRepository repo;
	public DeviceNoteServiceImpl(DeviceNoteRepository repo) {
		this.repo = repo; 
		}
	// Validation and business rules live here @Transactional 
	// single insert; ensures consistency if future logic expands (e.g., audit writes) 
	public DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest req) throws BadRequestException {
		// Validate header
		if (username == null || username.isBlank()) {
			throw new BadRequestException("Missing X-User header.");
			} 
		// Validate note
		if (req == null || req.getNote() == null || req.getNote().isBlank()) {
			throw new BadRequestException("Note must not be blank."); 
			}
		if (req.getNote().length() > 1000) { 
			throw new BadRequestException("Note must be at most 1000 characters."); 
			} 
		DeviceNote note = new DeviceNote(); 
		note.setDeviceId(deviceId); 
		note.setNote(req.getNote()); 
		note.setCreatedBy(username); 
		DeviceNote saved = repo.save(note);
		return new DeviceNoteResponse(saved.getId(), saved.getDeviceId(), saved.getNote(), saved.getCreatedAt(), saved.getCreatedBy()); } 
	
	// No transaction needed for read-only listing
	 public List<DeviceNoteResponse> listNotes(Long deviceId, Integer limit) throws BadRequestException { 
		 int effectiveLimit = (limit == null) ? 20 : limit; if (effectiveLimit < 1 || effectiveLimit > 100) { 
			 throw new BadRequestException("Limit must be between 1 and 100."); 
			 } 
		 return repo.findByDeviceIdOrderByCreatedAtDesc(deviceId, PageRequest.of(0, effectiveLimit))
				 .stream() 
				 .map(n -> new DeviceNoteResponse(n.getId(), n.getDeviceId(), n.getNote(), n.getCreatedAt(), n.getCreatedBy()))
				 .toList(); }
	
	
}
