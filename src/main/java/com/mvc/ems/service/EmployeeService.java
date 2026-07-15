package com.mvc.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.ems.model.Employee;
import com.mvc.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository repository;
	
	public void addEmployee(Employee employee) {
		/*Resolving the Request*/
		repository.saveEmployee(employee);
		
	
	}

	public List<Employee> fetchAllEmployees() {
		List<Employee> employees=repository.displayAllEmp();
		
		if(employees.isEmpty()) {
			return null;
		}
		else {
			return employees;
		}
		
	}

	public Employee fetchEmployee(int id) {
		Employee empl=repository.displayById(id);
		
		if(empl==null) {
			return null;
		}
		else {
			return empl;
		}
	
	}
	public void modifyEmployee(Employee employee) {
		repository.updateEmployee(employee);
		
	}


	public void deleteEmployeeById(int id) {
		repository.removeEmployeeById(id);
		
	}

}
