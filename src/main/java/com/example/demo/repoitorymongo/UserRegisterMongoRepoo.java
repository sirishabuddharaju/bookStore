package com.example.demo.repoitorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.entitymongo.UserRegistermongo;

public interface UserRegisterMongoRepoo extends MongoRepository<UserRegistermongo,String> {

}
