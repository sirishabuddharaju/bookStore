package com.example.demo.repoitorymongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Books;
import com.example.demo.entitymongo.Booksmongo;

@Repository
public interface MongoBooksRepo extends MongoRepository<Booksmongo,String>{

	Books findByTitleIgnoreCase(String title);
	
}
