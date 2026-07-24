package com.digitalheroes.leaddeskmini.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="leads")
public class Lead implements Serializable{

	
	private static final long serialVersionUID = 2602867294972350617L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Name is required")
	private String name;
	
	@Email(message = "Enter a valid email")
	@NotBlank(message = "Email is required")
	private String email;
	
	@NotBlank(message = "Budget is required")
	private String budgetRange;
	
	@Column(length = 1000)
	private String message;
	
	private String status = "New";
	
	public Lead() {
	}
	
	public Lead(Long id,String name,String email,String budgetRange,String message, String status) {
		this.id=id;
		this.name=name;
		this.email=email;
		this.budgetRange=budgetRange;
		this.message=message;
		this.status=status;
		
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
	public String getBudgetRange() {
		return budgetRange;
	}
	public void setBudgetRange(String budgetRange) {
		this.budgetRange = budgetRange;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}	
		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
	
	

}
