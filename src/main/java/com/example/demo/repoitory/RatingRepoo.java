package com.example.demo.repoitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Ratings;

public interface RatingRepoo extends JpaRepository<Ratings, Long> {

    List<Ratings> findByCustomerId(Long customerId);

    List<Ratings> findByBooksId(Long bookId);
}
