package com.example.SalaryMS;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import com.example.SalaryMS.SalaryRequest;

//import com.example.SalaryMS.*;
import com.example.SalaryMS.SalaryRepository;
import com.example.SalaryMS.SalaryRequest;
import com.example.SalaryMS.SalaryResponse;
import org.springframework.web.reactive.function.client.WebClient;

//import com.example.EmployeeMS
//import com.example.SalaryMS.EmployeeResponse;



@RestController
@RequestMapping("/api/Salary")
public class SalaryController {
	 @Autowired
	 private SalaryRepository salaryRepository;
	 
	 // 1. You must declare the variable here as a class field!
	 private final WebClient employeeWebClient; 

	    // Constructor: Instantiate WebClient directly without needing a separate config file
	    public SalaryController(SalaryRepository salaryRepository) {
	        this.salaryRepository = salaryRepository;
	        
	        // Creates the WebClient pointing directly to your Employee Microservice
	        this.employeeWebClient = WebClient.builder()
	                .baseUrl("http://localhost:8081") 
	                .build();
	    }

	 @PostMapping("/details")
	 
	 public ResponseEntity<SalaryResponse> getSalaryDetails(@RequestBody SalaryRequest request) {
		
		   // 1. Extract the employee ID ("101") from the request body payload
		 // String id = request.getEmpid();
		
		 System.out.println("inside getSalaryDetails ");
		 String id = request.getEmpid();
		  
	        
	        // 2. Fetch the entity from hr.t_employee_details using the Primary Key (EMPID)
	        Optional<Salary> dbEmployee = salaryRepository.findById(id);
	        
	        // 3. Check if the database row exists
	        if (dbEmployee.isPresent()) {
	        	Salary salary = dbEmployee.get();
	            
	            // 4. Map only the firstName and lastName fields to the response object
	        	SalaryResponse response = new SalaryResponse();
	                      
	                  response.setName("abc");
	                 // response.setSalary("xyz");
	         		 System.out.println("inside getSalaryDetails ");
	         		 
	         		 //start
	         		 
	         		if (dbEmployee.isEmpty()) {
	                    System.out.println("Employee ID " + id + " not found in Salary database.");
	                    return ResponseEntity.notFound().build();
	                }

	         		Map<String, String> employeeRequestMap = new HashMap<>();
	         		employeeRequestMap.put("empid", id); 

	         		EmployeeResponse empResponse = employeeWebClient.post()
	         		        .uri("/api/employees/details")
	         		        .bodyValue(employeeRequestMap) // Pass the map here directly
	         		        .retrieve()
	         		        .bodyToMono(EmployeeResponse.class)
	         		        .block();
	         		String firstName = empResponse != null ? (String) empResponse.getFirstName() : null;
	                String lastName = empResponse != null ? (String) empResponse.getLastName():null;
	               // SalaryResponse response = new SalaryResponse();
	                if (firstName != null && lastName != null) {
	                    response.setName(firstName + " " + lastName);
	                } else {
	                    response.setName("Unknown Employee");
	                }
	                response.setSalary(salary.getSalary());
	                
	                return ResponseEntity.ok(response);
	         		 //end

	                  //response.setSalary(salary.getSalary());
	        			
	            // Return HTTP 200 OK with the employee data
	           // return ResponseEntity.ok(response);
	        } else {
	            // Return HTTP 404 Not Found if no employee record matches the ID
	            return ResponseEntity.notFound().build();
	        } 
		 
	 }
}
