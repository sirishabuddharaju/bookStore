package com.example.demo.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.entity.Books;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.model.BooksDTO;
import com.example.demo.repoitory.BooksRepo;

class BooksServiceImplTest {

    @Mock
    private BooksRepo booksRepo;

    @InjectMocks
    private BooksServiceImpl booksService;

    private Books book;
    private BooksDTO booksDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        book = new Books();
        book.setId(1L);
        book.setTitle("Spring Boot Guide");
        book.setAuthor("John Doe");
        book.setPrice(250.0);
        book.setRating(4.5);

        booksDTO = new BooksDTO();
        booksDTO.setTitle("Spring Boot Guide");
        booksDTO.setAuthor("John Doe");
        booksDTO.setPrice(250.0);
        booksDTO.setRating(4.5);
    }

    // ✅ Test saveBooks()
    @Test
    void testSaveBooks_Success() {
        when(booksRepo.save(any(Books.class))).thenReturn(book);

        Books savedBook = booksService.saveBooks(booksDTO);

        assertNotNull(savedBook);
        assertEquals("Spring Boot Guide", savedBook.getTitle());
        verify(booksRepo, times(1)).save(any(Books.class));
    }

    // ✅ Test getDetailsBytitle() - Success
    @Test
    void testGetDetailsByTitle_Success() {
        when(booksRepo.findByTitleIgnoreCase("Spring Boot Guide")).thenReturn(book);

        Books foundBook = booksService.getDetailsBytitle("Spring Boot Guide");

        assertNotNull(foundBook);
        assertEquals("John Doe", foundBook.getAuthor());
        verify(booksRepo, times(1)).findByTitleIgnoreCase("Spring Boot Guide");
    }

    // ❌ Test getDetailsBytitle() - Book not found
    @Test
    void testGetDetailsByTitle_BookNotFound() {
        when(booksRepo.findByTitleIgnoreCase("Unknown Book")).thenReturn(null);

        assertThrows(BookNotFoundException.class, () -> {
            booksService.getDetailsBytitle("Unknown Book");
        });
    }

    // ✅ Test getAllBooksData()
    @Test
    void testGetAllBooksData_Success() {
        List<Books> booksList = Arrays.asList(book);
        when(booksRepo.findAll()).thenReturn(booksList);

        List<Books> result = booksService.getAllBooksData();

        assertEquals(1, result.size());
        assertEquals("Spring Boot Guide", result.get(0).getTitle());
        verify(booksRepo, times(1)).findAll();
    }

    // ✅ Test updateBookByTitle() - Success
    @Test
    void testUpdateBookByTitle_Success() {
        Books existingBook = new Books();
        existingBook.setId(1L);
        existingBook.setTitle("Spring Boot Guide");
        existingBook.setAuthor("John Doe");
        existingBook.setPrice(200.0);
        existingBook.setRating(4.0);

        BooksDTO updatedDTO = new BooksDTO();
        updatedDTO.setAuthor("Jane Doe");
        updatedDTO.setPrice(300.0);
        updatedDTO.setRating(4.8);

        when(booksRepo.findByTitleIgnoreCase("Spring Boot Guide")).thenReturn(existingBook);
        when(booksRepo.save(any(Books.class))).thenReturn(existingBook);

        Books updatedBook = booksService.updateBookByTitle("Spring Boot Guide", updatedDTO);

        assertNotNull(updatedBook);
        assertEquals("Jane Doe", updatedBook.getAuthor());
        assertEquals(300.0, updatedBook.getPrice());
        assertEquals(4.8, updatedBook.getRating());
        verify(booksRepo, times(1)).save(any(Books.class));
    }

    // ❌ Test updateBookByTitle() - Not Found
    @Test
    void testUpdateBookByTitle_BookNotFound() {
        when(booksRepo.findByTitleIgnoreCase("Unknown")).thenReturn(null);

        assertThrows(BookNotFoundException.class, () -> {
            booksService.updateBookByTitle("Unknown", booksDTO);
        });
    }

    // ✅ Test deleteBookByTitle() - Success
    @Test
    void testDeleteBookByTitle_Success() {
        when(booksRepo.findByTitleIgnoreCase("Spring Boot Guide")).thenReturn(book);
        doNothing().when(booksRepo).delete(book);

        booksService.deleteBookByTitle("Spring Boot Guide");

        verify(booksRepo, times(1)).delete(book);
    }

    // ❌ Test deleteBookByTitle() - Not Found
    @Test
    void testDeleteBookByTitle_BookNotFound() {
        when(booksRepo.findByTitleIgnoreCase("Unknown")).thenReturn(null);

        assertThrows(BookNotFoundException.class, () -> {
            booksService.deleteBookByTitle("Unknown");
        });
    }
}
