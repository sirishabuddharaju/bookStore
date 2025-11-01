package com.example.demo.model;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class ErrorMessage {

	private Integer statusCode;
	private String status;
	private String message;
	private List<?> list;
	private Map<String, Object> map; 
	public ErrorMessage(Integer statusCode, String status, String message, List<?> list) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.list = list;
	}
	public ErrorMessage(Integer statusCode, String status, String message, Map<String, Object> map) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.map = map;
	}
	public ErrorMessage(Integer statusCode, String status, String message) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
	}

	
}
