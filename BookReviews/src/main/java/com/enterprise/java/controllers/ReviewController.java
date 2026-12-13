package com.enterprise.java.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.enterprise.java.services.BookService;
import com.enterprise.java.services.ReviewService;

import com.enterprise.java.models.Review;

@Controller
public class ReviewController {
	
	@Autowired
	private ReviewService reviewSer;
	
	@Autowired
	private BookService bookSer;
	
	
	@RequestMapping("/reviewform/{bookId}")
	public String createBookReview(@PathVariable int bookId, Model model) {
		model.addAttribute("book", bookSer.getBook(bookId).orElse(null));
		
		model.addAttribute("reviews", reviewSer.getReviewsByBookId(bookId)); // Needed to retrieve the reviews for said books
		
		Review review = new Review();
		review.setBookId(bookId);
		model.addAttribute("review", review);
		
		return "reviewform";
	}
	
	@PostMapping("/saveReview")
	public String saveBookReview(@ModelAttribute("reviewForm") Review review) {
		reviewSer.saveReview(review);
		return "redirect:/books";
	}
	
	@GetMapping("/showReviews/{bookId}")
	public String showReviews(@PathVariable int bookId, Model model) {
		model.addAttribute("reviews", reviewSer.getReviewsByBookId(bookId));
		return "reviews";
	}
	
	// TO VERIFY REVIEWS HAVE BEEN INSERTED INTO THE TABLE VIA API
	@GetMapping("/api/reviews")
	@ResponseBody
	public List<Review> getAllReviewsJson() {
		return reviewSer.getAllReviews();
	}
	
}