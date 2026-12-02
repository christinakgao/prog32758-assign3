package com.enterprise.java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.enterprise.java.services.MyUserDetailsService;

@Controller
public class MainController {
	
	@Autowired
	private MyUserDetailsService mudSer;
	
	@RequestMapping("/")
	public String index() {
		return "index";
	}
	
	@RequestMapping("/login")
	public String login() {
		
		// Code to be inserted.
		return "login";
	}

}
