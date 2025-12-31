package com.example.demo.repoitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Books;
import com.example.demo.entity.Orders;

public interface OrderModuleRepo extends JpaRepository<Orders, Long> {

	
     //Custom query to find all orders placed by a specific customer within the last 7 days.
    // This is useful for restricting non-prime users from placing  more than one order per week.
	  @Query(value = "SELECT * FROM orders o WHERE o.customer_id = :customerId AND o.created_date > CURDATE() - INTERVAL 7 DAY", nativeQuery = true)
	  public List<Orders> findAnyLastweekPlaced(Long customerId);

	  
	    //whether a book with the given title actually exists or not.
	  @Query(value = "SELECT b FROM Books b WHERE b.title = :title")
	  public Books findByBookName(String title);
	
	

}
