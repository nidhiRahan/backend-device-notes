package com.devicenotes.DeviceNotes.services;

import java.util.List;

import org.apache.coyote.BadRequestException;

import com.devicenotes.DeviceNotes.entity.dto.CreateNoteRequest;
import com.devicenotes.DeviceNotes.entity.dto.DeviceNoteResponse;

public interface DeviceNoteService {

	public DeviceNoteResponse createNote(Long deviceId, String username, CreateNoteRequest request) throws BadRequestException;

	public List<DeviceNoteResponse> listNotes(Long deviceId, Integer limit)throws BadRequestException;

}
