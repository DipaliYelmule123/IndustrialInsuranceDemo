package com.industrial.insurance.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String email;
	    private String username;
	    private String password;
	    private String role;
	    @Column(name = "account_locked")
	    private int accountLocked;
	    
	    public User() {
	    }

		public User(Long id, String name, String email, String username, String password, String role,
				int accountLocked) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.username = username;
			this.password = password;
			this.role = role;
			this.accountLocked = accountLocked;	
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getName() {
			return name;
		}


		public void setName(String name) {
			this.name = name;
		}


		public String getEmail() {
			return email;
		}


		public void setEmail(String email) {
			this.email = email;
		}


		public String getUsername() {
			return username;
		}


		public void setUsername(String username) {
			this.username = username;
		}


		public String getPassword() {
			return password;
		}


		public void setPassword(String password) {
			this.password = password;
		}


		public String getRole() {
			return role;
		}


		public void setRole(String role) {
			this.role = role;
		}


		public int getAccountLocked() {
			return accountLocked;
		}


		public void setAccountLocked(int accountLocked) {
			this.accountLocked = accountLocked;
		}





}