package com.enterprise.java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.enterprise.java.services.BookService;
import com.enterprise.java.services.ReviewService;

@Controller
public class ReviewController {
	
	@Autowired
	private ReviewService reviewSer;
	
	@Autowired
	private BookService bookSer;

}
