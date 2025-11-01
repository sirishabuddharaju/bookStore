package com.example.demo.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Books;
import com.example.demo.model.BooksDTO;
import com.example.demo.model.ResponseMessage;
import com.example.demo.service.BooksService;
import com.example.demo.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="BooksRegister", description="BooksRegister and displaying ")
@RestController
public class BooksController {

	private static final Logger logger =LoggerFactory.getLogger(BooksController.class);
	@Autowired
	private BooksService booksService;
	
	@Operation(summary="Create The books to Register", description=" Books Registration or Storing")
	@ApiResponses({
	     @ApiResponse(responseCode = "201",description = "Books registered successfully"),
	     @ApiResponse(responseCode = "400",description = "Books registration failed"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	@PostMapping("/savebooks")
	public ResponseEntity<ResponseMessage> booksRegister(@RequestBody BooksDTO booksDTO)
	{
		logger.info("Books registration controller layer has started to storing books");
		try
		{
			if(booksDTO.getTitle()==null || booksDTO.getTitle().isEmpty() || booksDTO.getAuthor()==null || booksDTO.getAuthor().isEmpty() || booksDTO.getPrice()==null || booksDTO.getPrice()==0.0 || booksDTO.getRating()==null || booksDTO.getRating()==0.0)
			{
				logger.debug("Received BookData:{ }",booksDTO);
				logger.warn("Title or Author or Price or Ratings are missing");
				logger.error("missing data cannot process the task bad request");				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"Title,author,Price,Rating cannot be empty or Zero"));
			}
			Books saveBooks = booksService.saveBooks(booksDTO);
			if(saveBooks!=null)
			{
				 logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_BOOKS_REGISTRATION_CREATION_SUCCESS\" .");    
                 return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online books save successfully" ,saveBooks));
		      }
		    else {
		    	 logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_Books_CREATION_FAILED\" ."); 
	             logger.info("Registration controller layer calling completed");  
	             logger.warn("Books Registration service return null : Books registration failed"); 
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Books Registration Failed" ,saveBooks));

		 }
		 }
		catch (Exception e) {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	
	@Operation(summary="get The books by title", description=" Getting Books by title ")
	@ApiResponses({
	     @ApiResponse(responseCode = "201",description = "Book retrived successfully"),
	     @ApiResponse(responseCode = "400",description = "Getting Books failed"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	@GetMapping("/BookDetails/{title}")
	public ResponseEntity<ResponseMessage> getBookDetails(@PathVariable String title) {
	    Books detailsByTitle = booksService.getDetailsBytitle(title);
	    return ResponseEntity.ok(
	            new ResponseMessage(
	                    HttpURLConnection.HTTP_OK,
	                    Constants.SUCCESS,
	                    "Book fetched successfully with title: " + title,
	                    detailsByTitle
	            )
	    );
	}

		
	@Operation(summary="get All The books ", description=" Getting All Books  ")
	@ApiResponses({
	     @ApiResponse(responseCode = "201",description = "Books retrived successfully"),
	     @ApiResponse(responseCode = "400",description = "Getting Books failed"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	@GetMapping("/allBooksdetails")
	public ResponseEntity<ResponseMessage> getAllBooksDetails()
	{
		try {
			List<Books> AllBooks = booksService.getAllBooksData();
			if(AllBooks!= null)
			{
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCCESS,"Data Fetched Successfully",AllBooks));
			}
			else
			{
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND,Constants.FAILED,"Books not found"));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
		
	}

	@Operation(summary="update The books ", description=" Getting Book by title and updating")
	@ApiResponses({
	     @ApiResponse(responseCode = "201",description = "Book updated successfully"),
	     @ApiResponse(responseCode = "400",description = "Book Updation failed"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	@PutMapping("/updatebook/{title}")
	public ResponseEntity<ResponseMessage> updateBookByTitle(@PathVariable String title, @RequestBody BooksDTO booksDTO) {
	    Books updatedBook = booksService.updateBookByTitle(title, booksDTO);

	    return ResponseEntity.status(HttpStatus.OK)
	            .body(new ResponseMessage(
	                    HttpURLConnection.HTTP_OK,
	                    Constants.SUCCESS,
	                    "Book updated successfully with title: " + title,
	                    updatedBook
	            ));
	}


	@Operation(summary="Deleting The books ", description=" Deleting Books according to title")
	@ApiResponses({
	     @ApiResponse(responseCode = "201",description = "Book Deleted successfully"),
	     @ApiResponse(responseCode = "400",description = "Deletion of book failed"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	     })
	
	
	
	@DeleteMapping("/delete/{title}")
	public ResponseEntity<ResponseMessage> deleteBookByTitle(@PathVariable String title) {
	
	   	    booksService.deleteBookByTitle(title);

	    // Success response
	    return ResponseEntity.ok(new ResponseMessage(
	            HttpURLConnection.HTTP_OK,
	            Constants.SUCCESS,
	            "Book deleted successfully with title: " + title
	    ));
	}

}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

