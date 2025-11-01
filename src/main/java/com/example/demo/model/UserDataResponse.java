package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDataResponse{

	    private Long  id;
		private String firstName;
		private String lastName;		
		private String email;
		
	}

