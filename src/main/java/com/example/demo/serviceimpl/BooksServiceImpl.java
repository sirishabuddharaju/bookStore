package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Books;
import com.example.demo.entitymongo.Booksmongo;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.model.BooksDTO;
import com.example.demo.repoitory.BooksRepo;
import com.example.demo.repoitorymongo.MongoBooksRepo;
import com.example.demo.service.BooksService;
@Service
public  class BooksServiceImpl implements BooksService{

	@Autowired
	private BooksRepo booksRepo;
	@Autowired MongoBooksRepo mongoBooksRepo;
	@Override
	public Books saveBooks(BooksDTO booksDTO) {
		Books book=new Books();
		try
		{
		book.setTitle(booksDTO.getTitle());
		book.setAuthor(booksDTO.getAuthor());
		book.setPrice(booksDTO.getPrice());
        book.setRating(booksDTO.getRating());
        booksRepo.save(book);
        
        // saved to mongodb
        Booksmongo books= new Booksmongo();
        books.setTitle(booksDTO.getTitle());
		books.setAuthor(booksDTO.getAuthor());
		books.setPrice(booksDTO.getPrice());
        books.setRating(booksDTO.getRating());
        mongoBooksRepo.save(books);
        
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return book;
		
		
	}
	@Override
	public Books getDetailsBytitle(String title) {
		Books bookData = booksRepo.findByTitleIgnoreCase(title.trim());
		if(bookData!=null)
		{
			return bookData;
		}
		else
		{
			throw new BookNotFoundException("No Books Present with this title");
		}
	}
	
	@Override
	@Cacheable(value="getAllBooks")
	public List<Books> getAllBooksData() {
			return booksRepo.findAll();
		}
	@Override
    public Books updateBookByTitle(String title, BooksDTO booksDTO) {
       Books book = booksRepo.findByTitleIgnoreCase(title.trim());
        if (book == null) {  // <- IMPORTANT: check null first
            throw new BookNotFoundException("No Books Present with this title: " + title);
        }

        // Update fields only if non-null
        book.setTitle(booksDTO.getTitle() != null ? booksDTO.getTitle() : book.getTitle());
        book.setAuthor(booksDTO.getAuthor() != null ? booksDTO.getAuthor() : book.getAuthor());
        book.setPrice(booksDTO.getPrice() != null ? booksDTO.getPrice() : book.getPrice());
        book.setRating(booksDTO.getRating() != null ? booksDTO.getRating() : book.getRating());

        return booksRepo.save(book);
    }

    @Override
    public void deleteBookByTitle(String title) {
    	Books book = booksRepo.findByTitleIgnoreCase(title.trim());

        if (book == null) {  // <- check null first
            throw new BookNotFoundException("No Books Present with this title: " + title);
        }

        booksRepo.delete(book); 
    }
}
