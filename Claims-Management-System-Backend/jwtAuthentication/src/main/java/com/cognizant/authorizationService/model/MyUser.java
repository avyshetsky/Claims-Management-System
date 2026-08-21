package com.ayushi.authorizationService.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * This is the model class for MyUser
 */ 
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "myuser")
public class MyUser {

	@Id
	@Column(name = "memberid")
	private String memberid;

	@Column(name = "username")
	private String username;

	@Column(name = "password")
	private String password;

	private String token;
	/**
	* All ArgsConstructor
	*/ 
	public MyUser(String memberid, String username, String password) {
		super();
		this.memberid = memberid;
		this.username = username;
		this.password = password;
	}
}
