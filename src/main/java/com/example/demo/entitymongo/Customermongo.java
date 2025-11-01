package com.example.demo.entitymongo;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="customers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customermongo {

		@Id
		
		private String id;

		@Column(name = "email")
		private String email;
		
		@Column(name = "name")
		private String name;
		
		@CreationTimestamp
		@Column(name = "created_date", updatable = false) 
		private LocalDateTime createdDate;
		
		
		@UpdateTimestamp
		@Column(name = "updatedDate", updatable = false)
		private LocalDateTime updatedDate;
		
		
	}

