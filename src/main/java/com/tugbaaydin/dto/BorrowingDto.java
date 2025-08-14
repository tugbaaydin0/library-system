package com.tugbaaydin.dto;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BorrowingDto {
	private Long id;
	private LocalDate borrowDate;
	private LocalDate returnDate;
	private Long memberId;
	private Long bookId;
}
