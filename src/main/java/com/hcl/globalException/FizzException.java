package com.hcl.globalException;

import org.springframework.http.HttpStatus;

public class FizzException extends RuntimeException {
    

   private final String reason;
   private final HttpStatus status;
	
	public FizzException( String  message,String reason , HttpStatus status) {
		   super(message);
		   
		   this.reason=reason;
		   this.status=status;
	}
	
	



	public HttpStatus getStatus() {
		return status;
	}





	public String getReason() {
		return reason;
	}
	
	
	
	
}
