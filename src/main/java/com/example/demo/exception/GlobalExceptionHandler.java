package com.example.demo.exception;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.demo.model.ErrorMessage;
import com.example.demo.utility.Constants;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(CustomerIdNotFoundException.class)
	public ResponseEntity<Object> handleExceptions(CustomerIdNotFoundException ex)
	{
		List<String> list = new ArrayList<>();
		list.add("Error Details : ID Not Found");
	    list.add("Error message : "+ex.getLocalizedMessage());
	    list.add("TimeStamp : "+System.currentTimeMillis());
	    ErrorMessage err = new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILURE,"customer id not found",list);
	    		return ResponseEntity.ok(err);
	}
	
	 @ExceptionHandler(InternalServerException.class)
	    public ResponseEntity<Object> handleInternalServerError(Exception ex) {
	        Map<String, Object> errorResponse = new HashMap<>();
	     	errorResponse.put("Error Details", "Internal server error occurred");
	        errorResponse.put("Error message : ",ex.getLocalizedMessage());
	        errorResponse.put("TimeStamp : ",System.currentTimeMillis());
	        ErrorMessage err = new ErrorMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED,"internal Server Error",errorResponse);
    		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
	 }
	 
	 @ExceptionHandler(BookNotFoundException.class)
	 public ResponseEntity<ErrorMessage> handleBookNotFoundException(BookNotFoundException ex) {
	     Map<String, Object> errorResponse = new HashMap<>();
	     errorResponse.put("Error Details", "Book Not Found Error occurred");
	     errorResponse.put("Error message", ex.getLocalizedMessage());
	     errorResponse.put("TimeStamp", System.currentTimeMillis());

	     ErrorMessage err = new ErrorMessage(
	             HttpURLConnection.HTTP_NOT_FOUND,
	             Constants.FAILED,
	             "Book Not Found",
	             errorResponse
	     );

	     // Return proper 404 response
	     return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	 }
	 
	 @ExceptionHandler(ResourceNotFoundException.class)
		public ResponseEntity<Object> handleResourceExceptions(ResourceNotFoundException ex)
		{
			List<String> list = new ArrayList<>();
			list.add("Error Details : ID Not Found");
		    list.add("Error message : "+ex.getLocalizedMessage());
		    list.add("TimeStamp : "+System.currentTimeMillis());
		    ErrorMessage err = new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILURE," No Item found with this id in the cart",list);
		    		return ResponseEntity.ok(err);
		}

	 @ExceptionHandler(RatingNotFoundException.class)
		public ResponseEntity<Object> handleExceptions(RatingNotFoundException ex)
		{
			List<String> list = new ArrayList<>();
			list.add("Error Details : Rating Not Found");
		    list.add("Error message : "+ex.getLocalizedMessage());
		    list.add("TimeStamp : "+System.currentTimeMillis());
		    ErrorMessage err = new ErrorMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILURE,"Ratings not found",list);
		    		return ResponseEntity.ok(err);
		}
}

