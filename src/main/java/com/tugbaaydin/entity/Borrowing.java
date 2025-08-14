package com.tugbaaydin.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "borrowings")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Borrowing {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private LocalDate borrowDate;
	private LocalDate returnDate;
	@ManyToOne
	@JoinColumn(name="member_id")
	private Member member;
	@ManyToOne
	@JoinColumn(name = "book_id")
	private Book book;
}
