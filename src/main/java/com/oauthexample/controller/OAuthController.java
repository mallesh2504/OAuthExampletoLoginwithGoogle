package com.oauthexample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OAuthController {
	
	@GetMapping("/")
	public String welocome() {
		return "Welcome to The OAuth Springboot";
	}

}
