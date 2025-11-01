package com.example.demo.repoitory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Books;

@Repository
public interface BooksRepo extends JpaRepository<Books,Long>{

	Books findByTitleIgnoreCase(String title);
	
}
