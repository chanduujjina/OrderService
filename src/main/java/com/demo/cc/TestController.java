package com.demo.cc;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class TestController {
	
	
	@GetMapping
	public ResponseEntity<String> getInventory(){
		return new ResponseEntity<>("test orders",HttpStatus.OK);
	}

}
