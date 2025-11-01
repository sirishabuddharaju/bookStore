package com.example.demo.entitymongo;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="books")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booksmongo {

	@Id	
	private String id;
	
	private String title;
	
	private String author;
	
	private Double price;
	
	private Double rating;
	
	@CreationTimestamp
	@Column(name = "created_date", updatable = false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	@Column(name = "updatedDate", updatable = false)
	private LocalDateTime updatedDate;
	
}
