package com.klef.fsd.restdb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import  lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
//@Getter
//@Setter
@NoArgsConstructor
public class User {
	private Long id;
	private String name;
	private String email;
	
	
	//public User(Long id, String name, String email) {
	//	super();
	//	this.id = id;
	//	this.name = name;
		//this.email = email;
	//}
	// public User() {
		//super();	
	//}
	

}
