package com.example.demo.repoitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Books;
import com.example.demo.entity.CartModule;
import com.example.demo.entity.Customer;

@Repository
public interface CartModuleRepo extends JpaRepository<CartModule,Long>{

	CartModule findByCustomerAndBooks(Customer customer, Books books);

    List<CartModule> findByCustomer(Customer customer);

	List<CartModule> findByCustomerId(Long customerId);

}
