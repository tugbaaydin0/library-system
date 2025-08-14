package com.tugbaaydin.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tugbaaydin.dto.BookDto;
import com.tugbaaydin.entity.Book;
import com.tugbaaydin.exception.ResourceNotFoundException;
import com.tugbaaydin.mapper.BookMapper;
import com.tugbaaydin.repository.BookRepository;
import com.tugbaaydin.service.IBookService;
@Service
public class BookServiceImpl implements IBookService {
	@Autowired
	private BookRepository bookRepository;
	@Autowired
	private BookMapper bookMapper;
	
	@Override
	public BookDto saveBook(BookDto bookDto) {
		Book book = bookMapper.toEntity(bookDto);
		return bookMapper.toDto(bookRepository.save(book));
	}

	@Override
	public BookDto getBookById(Long id) {
		Book book = bookRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Kitap bulunamadı: " + id));
		return bookMapper.toDto(book);
	}

	@Override
	public List<BookDto> getAllBooks() {
		return bookRepository.findAll()
				.stream()
				.map(bookMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public BookDto updateBook(Long id, BookDto bookDto) {
		Book book = bookRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Güncellenecek kitap bulunamadı: "+id));
		book.setTitle(bookDto.getTitle());
		book.setAuthor(bookDto.getAuthor());
		book.setIsbn(bookDto.getIsbn());
		return bookMapper.toDto(bookRepository.save(book));
	}

	@Override
	public void deleteBook(Long id) {
		bookRepository.deleteById(id);
	}

}
