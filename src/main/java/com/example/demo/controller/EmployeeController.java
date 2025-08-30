package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Employee;

@RestController
public class EmployeeController {
	
	List <Employee> list = new ArrayList<>();
	public EmployeeController() {
		list.add(new Employee(1,"Ruchi Singh", "Development"));
		list.add(new Employee(2,"Rahul Kumar", "Testing"));
		list.add(new Employee(3,"Ankit Sharma", "HR"));
	}


	// ✅ Get all employees
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(list);
    }

    // ✅ Add new employee
    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        list.add(employee);
        return new ResponseEntity<>(employee, HttpStatus.CREATED);
    }

    // ✅ Get employee by ID
    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        for (Employee emp : list) {
            if (emp.getId() == id) {
                return ResponseEntity.ok(emp);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
	
	// to update emplyee
	 @PutMapping("/employees/{id}")
	    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
	        for (Employee emp : list) {
	            if (emp.getId() == id) {
	                emp.setName(updatedEmployee.getName());
	                emp.setDepartment(updatedEmployee.getDepartment());
	                return ResponseEntity.ok(emp);
	            }
	        }
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	    }

	    // ✅ Delete employee
	    @DeleteMapping("/employees/{id}")
	    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
	        for (Employee emp : list) {
	            if (emp.getId() == id) {
	                list.remove(emp);
	                return ResponseEntity.ok("Employee deleted successfully.");
	            }
	        }
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found.");
	    }
	
}
