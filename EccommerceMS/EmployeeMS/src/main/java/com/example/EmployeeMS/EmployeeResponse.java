package com.example.EmployeeMS;
public class EmployeeResponse {
	
	private String firstName;
    private String lastName;
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	 public EmployeeResponse(String firstname, String lastname) {
	        this.firstName = firstname;
	        this.lastName = lastname;
	    }

}
