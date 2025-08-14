package com.tugbaaydin.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tugbaaydin.dto.BorrowingDto;
import com.tugbaaydin.entity.Book;
import com.tugbaaydin.entity.Borrowing;
import com.tugbaaydin.entity.Member;
import com.tugbaaydin.exception.ResourceNotFoundException;
import com.tugbaaydin.mapper.BorrowingMapper;
import com.tugbaaydin.repository.BookRepository;
import com.tugbaaydin.repository.BorrowingRepository;
import com.tugbaaydin.repository.MemberRepository;
import com.tugbaaydin.service.IBorrowingService;
@Service
public class BorrowingServiceImpl implements IBorrowingService{
	
    @Autowired
    private BorrowingRepository borrowingRepository;

    @Autowired
    private BorrowingMapper borrowingMapper;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public BorrowingDto borrowBook(BorrowingDto borrowingDto) {
        Member member = memberRepository.findById(borrowingDto.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Üye bulunamadı: " + borrowingDto.getMemberId()));

        Book book = bookRepository.findById(borrowingDto.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Kitap bulunamadı: " + borrowingDto.getBookId()));

        Borrowing borrowing = borrowingMapper.toEntity(borrowingDto, member, book);

        borrowing = borrowingRepository.save(borrowing);
        return borrowingMapper.toDto(borrowing);
    }

	@Override
	public List<BorrowingDto> getAllBorrowings() {
		return borrowingRepository.findAll()
				.stream()
				.map(borrowingMapper::toDto)
				.collect(Collectors.toList());
	}

}
