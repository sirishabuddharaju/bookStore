package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Books;
import com.example.demo.model.BooksDTO;

public interface BooksService {

	public Books saveBooks(BooksDTO booksDTO);

	public Books getDetailsBytitle(String title);

	public List<Books> getAllBooksData();
	
	Books updateBookByTitle(String title, BooksDTO booksDTO);
	
    void deleteBookByTitle(String title);

}
