package com.enterprise.java.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.enterprise.java.models.Book;
import com.enterprise.java.services.BookService;
import com.enterprise.java.services.ReviewService;

@Controller
public class BookController {
	
	@Autowired
	private BookService bookSer;
	
	@Autowired
	private ReviewService reviewSer;
	
	@RequestMapping("/books")
	public String getAllBooks(Model model) {
		model.addAttribute("books", bookSer.getAllBooks());
		return "books";
	}
	
	@RequestMapping("/books/{id}")
	@ResponseBody
	public Book getBook(@PathVariable int id, Model model) {
		return bookSer.getBook(id).orElse(null);
	}
	
	@RequestMapping("/addBook")
	public String bookForm(Model model) {
		model.addAttribute("book", new Book());
		return "bookform";
	}
	
	@RequestMapping("/saveBook")
	public String saveBook(@ModelAttribute Book book) {
		bookSer.saveBook(book);
		return "redirect:/books";
	}
	
	

}
