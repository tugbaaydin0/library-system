package com.tugbaaydin.controller;

import java.util.List;

import com.tugbaaydin.dto.BookDto;

public interface IBookController {
	BookDto saveBook(BookDto bookDto);
	BookDto getBookById(Long id);
	List<BookDto> getAllBooks();
	BookDto updateBook(Long id, BookDto bookDto);
	void deleteBook(Long id);
}
