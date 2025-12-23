package com.tcs.boot.advice;

import java.util.Date;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.context.request.WebRequest;

import com.tcs.boot.error.MyErrorResponse;

public class ErrorResponse {
	private String message;
	private Object details;

	public ErrorResponse(String message, Object details) {
		this.setMessage(message);
		this.setDetails(details);
	}

	protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		System.out.println("from mna");

//		ErrorResponse errorResponse = new ErrorResponse("Method Not Allowed", ex.getMessage());
		 MyErrorResponse errorResponse=new MyErrorResponse();
		  errorResponse.setErrorCode("415");
		  errorResponse.setMessage(ex.getMessage());
		  errorResponse.setTime(new Date());
		return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getDetails() {
		return details;
	}

	public void setDetails(Object details) {
		this.details = details;
	}
}