package com.example.demo.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BooksDTO
{

	@NotBlank(message="Title Cannot be Blank")
	@Schema(description="title",example="enter the title of book")
	@Column(name="title")
	private String title;
	
	@NotBlank(message="Autrhor cannot be Blank")
	@Schema(description="author name",example="enter the author name")
	@Column(name="author")
	private String author;
	
	@NotBlank(message="Price Cannot be null or Zero")
	@Schema(description="Price",example="enter the Price of book")
	@Column(name="price")
	private Double price;
	
	@NotBlank(message="Rating should be displayed")
	@Schema(description="rating",example="enter the book rating")
	@Column(name="rating")
	private Double rating;
	

	private LocalDateTime createdDate;
	

	private LocalDateTime updatedDate;
}
