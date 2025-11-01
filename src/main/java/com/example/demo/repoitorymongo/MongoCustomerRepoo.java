package com.example.demo.repoitorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Customer;
import com.example.demo.entitymongo.Customermongo;

@Repository  // its a optional
public interface MongoCustomerRepoo  extends MongoRepository<Customermongo, String>{


}

