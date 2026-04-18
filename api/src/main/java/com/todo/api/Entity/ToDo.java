package com.todo.api.Entity;


import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.todo.api.Enum.Status;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class ToDo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private long id;
	
	private String title;
	private String description;
	
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	@Schema(type = "string", example = "string")
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@JsonIgnore
	@CreationTimestamp
	private LocalDateTime timeStampDateTime;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public LocalDateTime getTimeStampDateTime() {
		return timeStampDateTime;
	}
	public void setTimeStampDateTime(LocalDateTime timeStampDateTime) {
		this.timeStampDateTime = timeStampDateTime;
	}
	

}
