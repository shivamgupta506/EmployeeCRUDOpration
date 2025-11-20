package com.tasktest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmployeeController {

	@Autowired private EmployeeService employeeService;
	
	@GetMapping
	public String ping() {
		return "ok";
	}
	
	
	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>>  getAllEmployee()throws Exception{
		try {
			return ResponseEntity.ok(employeeService.getAllEmployee());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	@GetMapping("/getEmployeeById-{id}")
	public ResponseEntity<Employee>  getEmployeeById(@PathVariable Long id)throws Exception{
		try {
			return ResponseEntity.ok(employeeService.getEmployeeById(id));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	@DeleteMapping("/deleteById")
	public ResponseEntity<String> deleteById(@PathVariable Long id)throws Exception{
		try {
			return ResponseEntity.ok(employeeService.deleteById(id));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	@PostMapping("/addEmployee")
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp)throws Exception{
		try {
			return ResponseEntity.ok(employeeService.saveEmployee(emp));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
}
