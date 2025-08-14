package com.tugbaaydin.mapper;

import org.mapstruct.Mapper;

import com.tugbaaydin.dto.BookDto;
import com.tugbaaydin.entity.Book;
@Mapper(componentModel = "spring")
public class BookMapper {
	public BookDto toDto(Book book) {
        if (book == null) return null;

        return BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .available(book.isAvailable())
                .build();
    }

    public Book toEntity(BookDto dto) {
        if (dto == null) return null;

        return Book.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .isbn(dto.getIsbn())
                .available(dto.isAvailable())
                .build();
    }
}
