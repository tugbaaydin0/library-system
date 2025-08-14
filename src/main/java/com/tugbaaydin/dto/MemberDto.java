package com.tugbaaydin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberDto {
	private Long id;
	@NotBlank(message = "name cannot be blank")
	private String name;
	@Email(message = "please provide a valid email")
	@NotBlank(message = "email cannot be blank")
	private String email;
	
}
