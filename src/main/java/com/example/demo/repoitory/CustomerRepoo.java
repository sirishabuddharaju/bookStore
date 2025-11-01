package com.example.demo.repoitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Customer;

@Repository  // its a optional
public interface CustomerRepoo  extends JpaRepository<Customer, Long>{

}

