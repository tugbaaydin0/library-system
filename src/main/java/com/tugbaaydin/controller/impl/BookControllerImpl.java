package com.tugbaaydin.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tugbaaydin.controller.IBookController;
import com.tugbaaydin.dto.BookDto;
import com.tugbaaydin.service.IBookService;

import jakarta.validation.Valid;
@RestController
@RequestMapping(path= "/rest/api/books")
public class BookControllerImpl implements IBookController{
	
	@Autowired
	private IBookService bookService;
	
	@PostMapping("/save")
	@Override
	public BookDto saveBook(@Valid @RequestBody BookDto bookDto) {
		return bookService.saveBook(bookDto);
	}
	
	@GetMapping("/list/{id}")
	@Override
	public BookDto getBookById(@PathVariable Long id) {
		return bookService.getBookById(id);
	}
	@GetMapping("/list")
	@Override
	public List<BookDto> getAllBooks() {
		return bookService.getAllBooks();
	}
	@PutMapping("/update/{id}")
	@Override
	public BookDto updateBook(@PathVariable Long id, @Valid @RequestBody BookDto bookDto) {
		return bookService.updateBook(id, bookDto);
	}
	@DeleteMapping("/delete/{id}")
	@Override
	public void deleteBook(@PathVariable Long id) {
		bookService.deleteBook(id);
		
	}

}
