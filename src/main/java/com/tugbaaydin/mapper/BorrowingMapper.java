package com.tugbaaydin.mapper;

import org.mapstruct.Mapper;

import com.tugbaaydin.dto.BorrowingDto;
import com.tugbaaydin.entity.Book;
import com.tugbaaydin.entity.Borrowing;
import com.tugbaaydin.entity.Member;
@Mapper(componentModel = "spring")
public class BorrowingMapper {
	 public BorrowingDto toDto(Borrowing borrowing) {
	        if (borrowing == null) return null;

	        return BorrowingDto.builder()
	                .id(borrowing.getId())
	                .borrowDate(borrowing.getBorrowDate())
	                .returnDate(borrowing.getReturnDate())
	                .memberId(borrowing.getMember().getId())
	                .bookId(borrowing.getBook().getId())
	                .build();
	    }

	    public Borrowing toEntity(BorrowingDto dto, Member member, Book book) {
	        if (dto == null) return null;

	        return Borrowing.builder()
	                .id(dto.getId())
	                .borrowDate(dto.getBorrowDate())
	                .returnDate(dto.getReturnDate())
	                .member(member)
	                .book(book)
	                .build();
	    }
}
