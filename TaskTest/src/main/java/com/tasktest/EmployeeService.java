package com.tasktest;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {
	@Autowired private EmployeeRepository employeeRepository;

	public List<Employee> getAllEmployee() {
		return employeeRepository.findAll();
	}

	public Employee getEmployeeById(Long id) throws Exception {
		try {
			if(id==null) {
				throw new Exception("Employee Id must be Requrid");
			}
			Employee emp = employeeRepository.findById(id).orElseThrow(()->new Exception("Employee Not Found for this : "+id));
			return emp;
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
		
	}

	public String deleteById(Long id) throws Exception{
		try {
			if(id==null) {
				throw new Exception("Employee Id must be Requrid");
			}
			employeeRepository.deleteById(id);
			return "Record deleted";
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}
	
	public Employee saveEmployee(Employee emp)throws Exception{
		try {
			validateRequest(emp);
			if(employeeRepository.isExists(emp.getName())) {
				throw new Exception("Employee already exists");
			}
			
			Employee employee= new Employee();
			employee.setName(emp.getName());
			employee.setSalary(emp.getSalary());
			return employeeRepository.save(employee);
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
	}

	private void validateRequest(Employee emp) throws Exception {
		if(Objects.isNull(emp)) {
			throw new Exception("Invalid Request");
		}
		if(emp.getName()==null) {
			throw new Exception("Employee Name is required");
		}
		if(emp.getSalary()==null || emp.getSalary()<=0) {
			throw new Exception("Employee Salary must be required or Salary must be grater then Zero");
		}
		
	}
	
}
