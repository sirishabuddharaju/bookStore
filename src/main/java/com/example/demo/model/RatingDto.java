package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class RatingDto {
	
	private Long customerId;
	private Long bookid;
	private int rate;
	private String reviewText;
}
