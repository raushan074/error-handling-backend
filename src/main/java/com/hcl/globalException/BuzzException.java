package com.hcl.globalException;

import org.springframework.http.HttpStatus;

public class BuzzException  extends RuntimeException{
    

	private final String reason;
	private final HttpStatus status;
	
	public BuzzException(HttpStatus status,String  message, String reason) {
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
