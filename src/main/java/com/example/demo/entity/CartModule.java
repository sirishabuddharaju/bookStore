package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="Cart")
@AllArgsConstructor
@NoArgsConstructor
public class CartModule {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="quantity")
	private int quantity;
	
	@Column(name="totalprice")
	private double totalprice;
	
	@ManyToOne
	@JoinColumn(name="book_id")
	private Books books;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;

	public CartModule(int quantity, Books books, Customer customer) {
		super();
		this.quantity = quantity;
		this.books = books;
		this.customer = customer;
	}

}
