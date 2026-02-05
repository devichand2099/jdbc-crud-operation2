package com.jsp.jdbc_prepared_statement_crud_operation.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class Student implements Serializable
{
	/**
	 * Author Devichand Kumar
	 */
	
	private int id;
	private String name;
	private String email;
	private long phone;
	private LocalDate dob;
	private String gender;
	

	

	public Student(String name, String email, long phone, LocalDate dob, String gender) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.dob = dob;
		this.gender = gender;
	}

	public Student(int id, String name, String email, long phone, LocalDate dob, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.dob = dob;
		this.gender = gender;
	}

	public int getId() 
	{
		return id;
	}

	public void setId(int id) 
	{
		this.id = id;
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public String getEmail() 
	{
		return email;
	}

	public void setEmail(String email)
	{
		this.email = email;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) 
	{
		this.phone = phone;
	}

	public LocalDate getDob()
	{
		return dob;
	}

	public void setDob(LocalDate date) 
	{
		this.dob =dob;
	}
	public String getGender()
	{
		return gender;
	}
	public void setGender()
	{
		this.gender=gender;
	}

	@Override
	public String toString() 
	{
		return "ID is :"+id+" Name is "+name+" Email is :"+email+" Phone is :"+phone+" ssDate is :"+dob;
	}


}
