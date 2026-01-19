package com.devicenotes.DeviceNotes.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "device_note") 
public class DeviceNote {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY) 
 private Long id; 
 
 @Column(name = "device_id", nullable = false) 
 private Long deviceId; 
 
 @Column(name = "note", nullable = false, columnDefinition = "TEXT") 
 private String note;
 
 @Column(name = "created_at", nullable = false, updatable = false) 
 private Instant createdAt = Instant.now(); 
 
 @Column(name = "created_by", nullable = false, length = 100) 
 private String createdBy;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public Long getDeviceId() {
	return deviceId;
}

public void setDeviceId(Long deviceId) {
	this.deviceId = deviceId;
}

public String getNote() {
	return note;
}

public void setNote(String note) {
	this.note = note;
}

public Instant getCreatedAt() {
	return createdAt;
}

public void setCreatedAt(Instant createdAt) {
	this.createdAt = createdAt;
}

public String getCreatedBy() {
	return createdBy;
}

public void setCreatedBy(String createdBy) {
	this.createdBy = createdBy;
}
	
	
	
}
