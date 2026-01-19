package com.devicenotes.DeviceNotes.controller;

import org.slf4j.LoggerFactory;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devicenotes.DeviceNotes.entity.dto.CreateNoteRequest;
import com.devicenotes.DeviceNotes.entity.dto.DeviceNoteResponse;
import com.devicenotes.DeviceNotes.services.DeviceNoteService;

@RestController
@RequestMapping("/api/v1/devices/{deviceId}/notes")
public class DeviceNoteController {
	private static final Logger log = LoggerFactory.getLogger(DeviceNoteController.class);
	private final DeviceNoteService service;

	public DeviceNoteController(DeviceNoteService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<DeviceNoteResponse> create(@PathVariable Long deviceId,
			@RequestHeader(value = "X-User", required = false) String username,
			@RequestBody CreateNoteRequest request) throws BadRequestException {
		log.info("CreateNote request: deviceId={}, username={}", deviceId, username);
		DeviceNoteResponse resp = service.createNote(deviceId, username, request);
		log.info("Note created: noteId={}, deviceId={}", resp.id(), resp.deviceId());
		return ResponseEntity.ok(resp);
	}

	@GetMapping
	public ResponseEntity<List<DeviceNoteResponse>> list(@PathVariable Long deviceId,
			@RequestParam(value = "limit", required = false) Integer limit) throws BadRequestException {
		log.info("ListNotes request: deviceId={}, limit={}", deviceId, limit);
		List<DeviceNoteResponse> resp = service.listNotes(deviceId, limit);
		return ResponseEntity.ok(resp);
	}
}
