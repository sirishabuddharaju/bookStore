package com.example.demo.repoitory;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.UserRegister;

@Repository
public interface UserRegisterRepo extends JpaRepository <UserRegister,Long>{

	UserRegister findByEmail(String email);

}
