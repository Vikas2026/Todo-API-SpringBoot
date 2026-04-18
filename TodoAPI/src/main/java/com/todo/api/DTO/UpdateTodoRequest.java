package com.todo.api.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.todo.api.Enum.Status;

import io.swagger.v3.oas.annotations.media.Schema;

public class UpdateTodoRequest {
	
		private long id;
	    private String title;
	    private String description;
	    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
		@Schema(type = "string", example = "string")
	    private Status status;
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
	    

}
