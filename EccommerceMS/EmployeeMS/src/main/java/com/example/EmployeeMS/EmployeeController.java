package com.example.EmployeeMS;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeRepository employeeRepository;
	
    @PostMapping("/details")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@RequestBody EmployeeRequest request) {
        
        // 1. Extract the employee ID ("101") from the request body payload
        String id = request.getEmpid();
        
        // 2. Fetch the entity from hr.t_employee_details using the Primary Key (EMPID)
        Optional<Employee> dbEmployee = employeeRepository.findById(id);
        
        // 3. Check if the database row exists
        if (dbEmployee.isPresent()) {
            Employee emp = dbEmployee.get();
            
            // 4. Map only the firstName and lastName fields to the response object
            EmployeeResponse response = new EmployeeResponse(
                emp.getFirstName(), 
                emp.getLastName()
            );
            
            // Return HTTP 200 OK with the employee data
            return ResponseEntity.ok(response);
        } else {
            // Return HTTP 404 Not Found if no employee record matches the ID
            return ResponseEntity.notFound().build();
        } // <-- Closes the else block
    } // <-- Closes the getEmployeeDetails method
} // <-- Closes the EmployeeController class
