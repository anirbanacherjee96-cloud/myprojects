package com.main.DepartmentMS;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.DepartmentMS.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import com.example.EmployeeMS.EmployeeRepository;
//import com.example.EmployeeMS.EmployeeResponse;



@RestController
@RequestMapping("/api/department")



public class DepartmentController {
	
    private static final Logger log = LoggerFactory.getLogger(DepartmentController.class);

	
	@Autowired
	private DepartmentRepository depratmentrepository;
	
	@PostMapping("/details")
	public ResponseEntity<DepartmentResponse> getdepartmentdetails (@RequestBody DepartmentRequest request)
	
	{
	
		log.info("[FLOW] inside anirban  getdepartmentdetails {}");
	System.out.println("anirbanis here with tania");
	System.out.println("test log for tania");
		
		String deptid=request.getDeptid();
		Optional<DepartmentEntity> dbEmployee = depratmentrepository.findById(deptid);
		
	

		if (dbEmployee.isPresent()) {
			
		
			log.info("[FLOW] inside tania  getdepartmentdetails {}");


            DepartmentEntity dept = dbEmployee.get();
            
            DepartmentResponse response = new DepartmentResponse(
                dept.getDepartment()
            );
            
            return ResponseEntity.ok(response);
        }
        
        // Return a 404 Status with your custom error message text
		else 
		{
			 DepartmentResponse errorResponse = new DepartmentResponse(
		                "Invalid department ID: " + deptid + " is not present in DB");
		                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        
		}
		
	
	//return null;
	
		
	}

}
