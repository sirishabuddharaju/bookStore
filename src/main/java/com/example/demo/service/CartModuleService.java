package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.CartModule;

public interface CartModuleService {

	CartModule insertIntoCart(Long customerId, Long bookId, int quantity);

	List<CartModule> getAllCartItems();

	CartModule getCartItemById(Long id);

	CartModule updateCartItem(Long id, int quantity);

	String deleteCartItem(Long id);

	List<CartModule> getCartByCustomer(Long customerId);

}
