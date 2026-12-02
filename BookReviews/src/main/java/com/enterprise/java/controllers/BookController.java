package com.enterprise.java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.enterprise.java.services.BookService;
import com.enterprise.java.services.ReviewService;

@Controller
public class BookController {
	
	@Autowired
	private BookService bookSer;
	
	@Autowired
	private ReviewService reviewSer;
	
	@RequestMapping("/books")
	public String getAllBooks() {
		
		// Code to be inserted.
		return "books";
	}

}
