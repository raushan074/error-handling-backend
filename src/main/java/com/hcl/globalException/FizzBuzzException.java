package com.hcl.globalException;

import org.springframework.http.HttpStatus;

public class FizzBuzzException extends RuntimeException {

	private final HttpStatus status;
   
    private final String reason;
     
	 public FizzBuzzException(String message, String reason, HttpStatus status) {
		   super(message);
		   this.status=status;
		   this.reason=reason;
	 }
	 
	 



	public HttpStatus getStatus() {
		return status;
	}





	public String getReason() {
		return reason;
	}
	 
	 
	 
}
