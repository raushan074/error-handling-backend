package com.hcl.globalExceptionController;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hcl.globalException.BuzzException;
import com.hcl.globalException.FizzBuzzException;
import com.hcl.globalException.FizzException;

@RestControllerAdvice
public class GloabalExceptionController {
	
	@ExceptionHandler(BuzzException.class)
	public ResponseEntity<Map<String,Object>>handleBuzzException(BuzzException ex){
		
		   Map<String, Object>body =new HashMap<>();
		   body.put("message", ex.getMessage());
		   body.put("errorReason", ex.getReason());
		   
		   
		   return new ResponseEntity<>(body,ex.getStatus());
		   
	}
	
	
	@ExceptionHandler(FizzBuzzException.class)
	public ResponseEntity<Map<String, Object>>handleFizzBuzzException(FizzBuzzException ex){
		
		   Map<String, Object>body =new HashMap<>();
		   body.put("message", ex.getMessage());
		   body.put("errorReason", ex.getReason());
		   
		   return new ResponseEntity<>(body,ex.getStatus());
		   
		   
	}
	
	
	@ExceptionHandler(FizzException.class)
	public ResponseEntity<Map<String, Object>>handleFizzBuzzException(FizzException ex){
		
		Map<String, Object>body =new HashMap<>();
		   body.put("message", ex.getMessage());
		   body.put("errorReason", ex.getReason());
		   
		   
		   return new ResponseEntity<>(body,ex.getStatus());
		   
	}
	
	

}
