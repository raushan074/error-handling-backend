package com.hcl.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.service.FizzBuzzService;

@RestController
@RequestMapping("/controller_advice")
public class FizzBuzzController {
	
	@Autowired
	private FizzBuzzService fizzBuzzService;
	
	 @GetMapping("/{code}")
	 public ResponseEntity<?>getController(@PathVariable("code") String code){
		 
		      
		 switch (code.toLowerCase()) {
		    
		   case "fizz":
			    
			    return ResponseEntity.status(500).body(fizzBuzzService.fizz());
		
		   case "buzz":  
			   return ResponseEntity.status(400).body(fizzBuzzService.buzz());
			   
		   case "fizzbuzz":
			   return ResponseEntity.status(507).body(fizzBuzzService.fizzBuzzHandle());
			   
		   case "success":
			   return ResponseEntity.status(200).body(fizzBuzzService.message());
			   
			default:
				 throw new IllegalArgumentException("Unknown code :"+code);
		 }
	 }

}
