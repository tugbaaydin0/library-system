package com.tugbaaydin.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tugbaaydin.controller.IBorrowingController;
import com.tugbaaydin.dto.BorrowingDto;
import com.tugbaaydin.service.IBorrowingService;

import jakarta.validation.Valid;
@RestController
@RequestMapping(path = "rest/api/borrowing")
public class BorrowingControllerImpl implements IBorrowingController {
	@Autowired
	private IBorrowingService borrowingService;

	@PostMapping("/borrow")
	@Override
	public BorrowingDto borrowBook(@Valid @RequestBody BorrowingDto borrowingDto) {
		return borrowingService.borrowBook(borrowingDto);
	}
	@GetMapping("/list")
	@Override
	public List<BorrowingDto> getAllBorrowings() {
		return borrowingService.getAllBorrowings();
	}

}
