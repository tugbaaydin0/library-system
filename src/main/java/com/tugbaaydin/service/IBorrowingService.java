package com.tugbaaydin.service;

import java.util.List;

import com.tugbaaydin.dto.BorrowingDto;

public interface IBorrowingService {
	BorrowingDto borrowBook(BorrowingDto borrowingDto);
	List<BorrowingDto> getAllBorrowings();
}
