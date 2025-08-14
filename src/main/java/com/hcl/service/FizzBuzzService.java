package com.hcl.service;

import java.util.HashMap;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hcl.globalException.BuzzException;
import com.hcl.globalException.FizzBuzzException;
import com.hcl.globalException.FizzException;

@Service
public class FizzBuzzService {
   
	public String fizz() {
		  
		   throw new FizzException("Fizz Exception has been thrown", "Internal Server Error",HttpStatus.BAD_REQUEST ); 
	}
	
	public String buzz() {
		
		   throw new BuzzException(HttpStatus.BAD_REQUEST,"BuzzException has been thrown", "Bad request");
	}
	
	public String fizzBuzzHandle() {
		   throw new FizzBuzzException("FizzBuzz exception has been thrown", "Insufficient storage",HttpStatus.INSUFFICIENT_STORAGE);
	}
	
	public HashMap<Object, Object> message() {
		   
		HashMap<Object, Object> mp=new HashMap<>();
		mp.put("message" ,"Successfully completed fizzbuzz test");
		mp.put("statusCode","200");
		
		return mp;
	}
}
