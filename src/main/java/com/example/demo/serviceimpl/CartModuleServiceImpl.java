package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Books;
import com.example.demo.entity.CartModule;
import com.example.demo.entity.Customer;
import com.example.demo.exception.BookNotFoundException;
import com.example.demo.exception.CustomerIdNotFoundException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repoitory.BooksRepo;
import com.example.demo.repoitory.CartModuleRepo;
import com.example.demo.repoitory.CustomerRepoo;
import com.example.demo.service.CartModuleService;

@Service
public class CartModuleServiceImpl implements CartModuleService {

	@Autowired
	private BooksRepo booksRepo;

	@Autowired
	private CustomerRepoo customerRepoo;

	@Autowired
	private CartModuleRepo cartModuleRepo;

	@Override
	public CartModule insertIntoCart(Long customerId, Long bookId, int quantity) {
		CartModule toCart = new CartModule();
		Customer customer = customerRepoo.findById(customerId)
				.orElseThrow(() -> new CustomerIdNotFoundException("No customer present with id"));
		Books book = booksRepo.findById(bookId)
				.orElseThrow(() -> new BookNotFoundException("No Boom Present with this Id"));

		CartModule cartItem = cartModuleRepo.findByCustomerAndBooks(customer, book);
		if (cartItem != null) {
			cartItem.setQuantity(cartItem.getQuantity() + quantity);
		} else {
			cartItem = new CartModule(quantity, book, customer);
		}

		cartItem.setTotalprice(cartItem.getQuantity() * book.getPrice());
		return cartModuleRepo.save(cartItem);
	}

	@Override
	public List<CartModule> getAllCartItems() {
		List<CartModule> allcartitems = cartModuleRepo.findAll();
		return allcartitems;
	}

	@Override
	public CartModule getCartItemById(Long id) {
		CartModule item = cartModuleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id: " + id));
		return item;
	}

	@Override
	public CartModule updateCartItem(Long id, int quantity) {
		CartModule existing = cartModuleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id: " + id));
		existing.setQuantity(quantity);
		existing.setTotalprice(existing.getBooks().getPrice() * quantity);
		return cartModuleRepo.save(existing);
	}

	@Override
	public String deleteCartItem(Long id) {
		CartModule item = cartModuleRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id: " + id));
		cartModuleRepo.delete(item);
		return "item Deleted from the cart sucessfully";
	}

	@Override
	public List<CartModule> getCartByCustomer(Long customerId) {
		Customer customer = customerRepoo.findById(customerId)                
				.orElseThrow(() -> new CustomerIdNotFoundException("Customer not found with id: " + customerId)); 
		List<CartModule> byCustomer = cartModuleRepo.findByCustomer(customer);
        return byCustomer;
     
//      List<CartModule> items=cartModuleRepo.findByCustomerId(customerId);
//        return items;
	}

}
