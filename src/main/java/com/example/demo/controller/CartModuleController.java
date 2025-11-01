package com.example.demo.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.CartModule;
import com.example.demo.model.ResponseMessage;
import com.example.demo.service.CartModuleService;
import com.example.demo.utility.Constants;

@RestController
public class CartModuleController {
	@Autowired
	private CartModuleService cartModuleService;

	@PostMapping("/addCart")
	public ResponseEntity<ResponseMessage> insertingItemsToCart(@RequestParam Long CustomerId,
			@RequestParam Long BookId, @RequestParam int quantity) {

		try {
			CartModule cartModule = cartModuleService.insertIntoCart(CustomerId, BookId, quantity);
			if (cartModule != null) {
//		       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online bookstore save successfully", userRegister));
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(
						HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "saved to cart  successfully", cartModule));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Saving to cart Failed", cartModule));

			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}

	@GetMapping("/getallitems")
	public ResponseEntity<ResponseMessage> getAllItemsFromCart() {
		try {
			List<CartModule> allitems = cartModuleService.getAllCartItems();
			if (!allitems.isEmpty()) {
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,
						Constants.SUCCESS, "All the items present in the cart", allitems));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseMessage(
						HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED, "No items found in cart", null));
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}

	@GetMapping("/getitem/{id}")
	public ResponseEntity<ResponseMessage> getCartItemById(@PathVariable Long id) {
		try {
			CartModule cartItem = cartModuleService.getCartItemById(id);
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
					"Cart item fetched successfully", cartItem));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseMessage(
					HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED, "Cart item not found", null));
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseMessage> updateCartItem(@PathVariable Long id, @RequestParam int quantity) {
		try {
			CartModule updated = cartModuleService.updateCartItem(id, quantity);
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
					"Cart item updated successfully", updated));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
							"Failed to update cart item: " + e.getMessage(), null));
		}
	}

	@DeleteMapping("/deletecartitem/{id}")
	public ResponseEntity<ResponseMessage> deleteCartItem(@PathVariable Long id) {
		try {
			String message = cartModuleService.deleteCartItem(id);
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, message));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
							"Failed to delete cart item: " + e.getMessage()));
		}
	}

	@GetMapping("/customer/{customerId}")
	public ResponseEntity<ResponseMessage> getCustomerCart(@PathVariable Long customerId) {
		try {
			List<CartModule> cartList = cartModuleService.getCartByCustomer(customerId);
			if (cartList.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND, Constants.FAILED,
								"No cart items found for this customer", null));
			}
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
					"Cart items fetched successfully", cartList));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
							"Error fetching customer cart: " + e.getMessage(), null));
		}
	}
}
