package com.tugbaaydin.controller;

import java.util.List;

import com.tugbaaydin.dto.BorrowingDto;

public interface IBorrowingController {
	BorrowingDto borrowBook(BorrowingDto borrowingDto);
	List<BorrowingDto> getAllBorrowings();
}
