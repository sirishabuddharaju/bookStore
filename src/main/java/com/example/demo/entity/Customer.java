package com.example.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customer") // optional but fine
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;

		@Column(name = "email")
		private String email;
		
		@Column(name = "name")
		private String name;
		
		@CreationTimestamp
		@Column(name = "created_date", updatable = false) 
		private LocalDateTime createdDate;
		
		
		@UpdateTimestamp
		@Column(name = "updatedDate")
		private LocalDateTime updatedDate;
		
		
	}

