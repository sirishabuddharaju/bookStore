package com.example.demo.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Ratings;
import com.example.demo.model.RatingDto;
import com.example.demo.model.ResponseMessage;
import com.example.demo.service.RatingService;
import com.example.demo.utility.Constants;

@RestController
@RequestMapping("/ratings")
public class RatingsController {

    @Autowired
    private RatingService ratingService;

    @GetMapping("/get")
    public String getData()
    {
    	return "api is working";
    }
    // Create new rating
    @PostMapping("/create")
    public ResponseEntity<ResponseMessage> createRating(@RequestBody RatingDto ratingDto) {
        try {
            Ratings rating = ratingService.createRatingReviews(ratingDto);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
                    "Rating saved successfully", rating));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                    e.getMessage()));
        }
    }

    // Get all ratings
    @GetMapping("/getAll")
    public ResponseEntity<ResponseMessage> getAllRatings() {
        try {
            List<Ratings> ratings = ratingService.getByAllReviews();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "All ratings fetched successfully", ratings));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                    e.getMessage()));
        }
    }

    // Get rating by ID
    @GetMapping("get/{id}")
    public ResponseEntity<ResponseMessage> getRatingById(@PathVariable Long id) {
        try {
            Ratings rating = ratingService.getRatingById(id);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "Rating found successfully", rating));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
                    e.getMessage()));
        }
    }

    //  Get ratings by customer ID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ResponseMessage> getRatingsByCustomerId(@PathVariable Long customerId) {
        try {
            List<Ratings> ratings = ratingService.getRatingsByCustomerId(customerId);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "Ratings fetched successfully for customer ID: " + customerId, ratings));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
                    e.getMessage()));
        }
    }

    // Get ratings by book ID
    @GetMapping("/book/{bookId}")
    public ResponseEntity<ResponseMessage> getRatingsByBookId(@PathVariable Long bookId) {
        try {
            List<Ratings> ratings = ratingService.getRatingsByBookId(bookId);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "Ratings fetched successfully for book ID: " + bookId, ratings));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
                    e.getMessage()));
        }
    }

    // Update rating
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseMessage> updateRating(@PathVariable Long id, @RequestBody RatingDto ratingDto) {
        try {
            Ratings updatedRating = ratingService.updateRating(id, ratingDto);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "Rating updated successfully", updatedRating));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                    e.getMessage()));
        }
    }

    // Delete rating
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseMessage> deleteRating(@PathVariable Long id) {
        try {
            ratingService.deleteRating(id);
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                    "Rating deleted successfully"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ResponseMessage(
                    HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
                    e.getMessage()));
        }
    }
}
