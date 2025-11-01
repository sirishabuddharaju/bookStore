package com.example.demo.model;

import java.util.List;

import lombok.Data;

@Data
public class ResponseMessage {
	
	private Integer statusCode;
	private String status;
	private String Message;
	private Object Data;
	private List<?> list;
	public ResponseMessage(Integer statusCode, String status, String message, Object data) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		Message = message;
		Data = data;
	}
	public ResponseMessage(Integer statusCode, String status, String message, List<?> list) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		Message = message;
		this.list = list;
	}
	public ResponseMessage(Integer statusCode, String status, String message) {
		super();
		this.statusCode = statusCode;
		this.status = status;
		Message = message;
	}
	

}
