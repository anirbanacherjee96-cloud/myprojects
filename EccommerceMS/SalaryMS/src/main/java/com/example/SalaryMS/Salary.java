package com.example.SalaryMS;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_salary_detaials", schema = "HR") // Maps to hr.t_employee_details
public class Salary {
	
	@Id 
    @Column(name = "EMPID")
    private String empid;

	 public Salary() {}

	@Column(name = "SALARY")
    private String salary;

	public String getEmpid() {
		return empid;
	}

	public void setEmpid(String empid) {
		this.empid = empid;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public Salary(String empid, String salary) {
		super();
		this.empid = empid;
		this.salary = salary;
	}


}
