package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Ratings;
import com.example.demo.model.RatingDto;

public interface RatingService {

    Ratings createRatingReviews(RatingDto ratingDto);

    List<Ratings> getByAllReviews();

    Ratings getRatingById(Long id);

    List<Ratings> getRatingsByCustomerId(Long customerId);

    List<Ratings> getRatingsByBookId(Long bookId);

    Ratings updateRating(Long id, RatingDto ratingDto);

    void deleteRating(Long id);
}
