package com.todo.api.Enum;

import com.todo.api.Exception.InvalidStatusException;

public enum Status {

	PENDING(1),
	COMPLETED(2),
	IN_PROGRESS(3);

	private final int code;

	Status(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static Status fromCode(int code) {
		for (Status status : values()) {
			if (status.code == code) {
				return status;
			}
		}
		throw new InvalidStatusException("Invalid Status, Status Code : " + code + ", Not found");
	}
}
