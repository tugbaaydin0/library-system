package com.tugbaaydin.service;

import java.util.List;

import com.tugbaaydin.dto.BookDto;

public interface IBookService {

	BookDto saveBook(BookDto bookDto);
	BookDto getBookById(Long id);
	List<BookDto> getAllBooks();
	BookDto updateBook(Long id, BookDto bookDto);
	void deleteBook(Long id);
}
