package com.example.EmployeeMS;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;


	
	@Entity
	@Table(name = "T_EMPLOYEE_DETAILS", schema = "HR") // Maps to hr.t_employee_details
	public class Employee {

	    @Id 
	    @Column(name = "EMPID")
	    private String empid;

	    @Column(name = "FIRSTNAME")
	    private String firstName;

	    @Column(name = "LASTNAME")
	    private String lastName;

	    // Default constructor
	    public Employee() {}

	    // Getters and Setters
	    public String getEmpid() { return empid; }
	    public void setEmpid(String empid) { this.empid = empid; }

	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }

	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }

}
