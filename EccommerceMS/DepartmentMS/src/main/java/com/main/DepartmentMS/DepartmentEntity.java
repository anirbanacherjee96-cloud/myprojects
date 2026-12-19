package com.main.DepartmentMS;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_depratment_DETAILS", schema = "HR") // Maps to hr.t_employee_details

public class DepartmentEntity {
	
	
	
	@Id 
    @Column(name = "DEPTID")
    private String deptid;
	
	 @Column(name = "DEPRATMENT")
	    private String department;

	public String getDeptid() {
		return deptid;
	}

	public void setDeptid(String deptid) {
		this.deptid = deptid;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

}
