package com.devicenotes.DeviceNotes.entity.dto;

import java.time.Instant;

public record DeviceNoteResponse(Long id, Long deviceId, String note, Instant createdAt, String createdBy) {}

