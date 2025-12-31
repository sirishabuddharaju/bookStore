package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Books;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Ratings;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.exception.CustomerIdNotFoundException;
import com.example.demo.exception.RatingNotFoundException;
import com.example.demo.model.RatingDto;
import com.example.demo.repoitory.BooksRepo;
import com.example.demo.repoitory.CustomerRepoo;
import com.example.demo.repoitory.RatingRepoo;
import com.example.demo.service.RatingService;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private CustomerRepoo customerRepoo;

    @Autowired
    private BooksRepo booksRepo;

    @Autowired
    private RatingRepoo ratingRepoo;

    @Override
    public Ratings createRatingReviews(RatingDto ratingDto) {
        Customer customer = customerRepoo.findById(ratingDto.getCustomerId())
                .orElseThrow(() -> new CustomerIdNotFoundException("Customer Id Not Found"));
        Books books = booksRepo.findById(ratingDto.getBookid())
                .orElseThrow(() -> new BookNotFoundException("Book Id Not Found"));

        Ratings rating = new Ratings();
        rating.setBooks(books);
        rating.setCustomer(customer);
        rating.setRate(ratingDto.getRate());
        rating.setReviewText(ratingDto.getReviewText());

        return ratingRepoo.save(rating);
    }

    @Override
    public List<Ratings> getByAllReviews() {
        return ratingRepoo.findAll();
    }

    @Override
    public Ratings getRatingById(Long id) {
        return ratingRepoo.findById(id)
                .orElseThrow(() -> new RatingNotFoundException("Rating not found with ID: " + id));
    }

    @Override
    public List<Ratings> getRatingsByCustomerId(Long customerId) {
        List<Ratings> ratings = ratingRepoo.findByCustomerId(customerId);
        if (ratings.isEmpty()) {
            throw new RatingNotFoundException("No ratings found for Customer ID: " + customerId);
        }
        return ratings;
    }

    @Override
    public List<Ratings> getRatingsByBookId(Long bookId) {
        List<Ratings> ratings = ratingRepoo.findByBooksId(bookId);
        if (ratings.isEmpty()) {
            throw new RatingNotFoundException("No ratings found for Book ID: " + bookId);
        }
        return ratings;
    }

    @Override
    public Ratings updateRating(Long id, RatingDto ratingDto) {
        Ratings existing = ratingRepoo.findById(id)
                .orElseThrow(() -> new RatingNotFoundException("Rating not found with ID: " + id));

        existing.setRate(ratingDto.getRate());
        existing.setReviewText(ratingDto.getReviewText());

        return ratingRepoo.save(existing);
    }

    @Override
    public void deleteRating(Long id) {
        Ratings rating = ratingRepoo.findById(id)
                .orElseThrow(() -> new RatingNotFoundException("Rating not found with ID: " + id));
        ratingRepoo.delete(rating);
    }
}
