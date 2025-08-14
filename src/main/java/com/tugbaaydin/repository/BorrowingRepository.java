package com.tugbaaydin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tugbaaydin.entity.Borrowing;
@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {

}
