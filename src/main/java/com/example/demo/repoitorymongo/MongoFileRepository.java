package com.example.demo.repoitorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.entitymongo.FileEntitymongo;

public interface MongoFileRepository extends MongoRepository<FileEntitymongo,String>{

}
