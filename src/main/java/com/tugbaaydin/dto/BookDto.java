package com.tugbaaydin.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookDto {
	private Long id;
	@NotBlank(message="title cannot be blank")
	private String title;
	@NotBlank(message="author cannot be blank")
	private String author;
	@NotBlank(message="isbn cannot be blank")
	private String isbn;
	private boolean available;
}
