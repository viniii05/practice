//package com.tcs.boot.exception;
//
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseStatus;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import com.tcs.boot.error.MyErrorResponse;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//	@ExceptionHandler(value = (IllegalArgumentException.class))
//	@ResponseStatus(HttpStatus.BAD_REQUEST)
//	public ResponseEntity<Map<String,MyErrorResponse>> handleHandler(IllegalArgumentException ex){
//		
//		MyErrorResponse response=new MyErrorResponse();
//		response.setErrorCode("400");
//		response.setMessage(ex.getMessage());
//		response.setTime(new Date());
//		
//		Map<String, MyErrorResponse> errorMsg = new HashMap<>();
//		errorMsg.put("error",response);
//		return ResponseEntity.status(400).body(errorMsg);
//	}
//	
//	
//	
//	@ExceptionHandler(value = Exception.class)
//	@ResponseStatus(HttpStatus.BAD_REQUEST)
//	public ResponseEntity<Map<String,MyErrorResponse>> handleHandler(Exception ex){
//		
//		MyErrorResponse response=new MyErrorResponse();
//		response.setErrorCode("400");
//		response.setMessage(ex.getMessage());
//		response.setTime(new java.util.Date(2025-11-11-11-11));
//		
//		Map<String, MyErrorResponse> errorMsg = new HashMap<>();
//		errorMsg.put("error",response);
//		return ResponseEntity.status(400).body(errorMsg);
//	}
//}
