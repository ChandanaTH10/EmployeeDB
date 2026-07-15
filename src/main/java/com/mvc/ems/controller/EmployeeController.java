package com.mvc.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.mvc.ems.model.Employee;
import com.mvc.ems.service.EmployeeService;

@Controller
public class EmployeeController 
{

	@Autowired
	private EmployeeService service;
	
	@RequestMapping("/save-employee")
	//public ModelAndView createEmployee(String name,String email,String desc,int salary){ 
		/*Employee employee = new Employee();
		employee.setName(name);
		employee.setEmail(email);
		employee.setDesc(desc);
		employee.setSalary(salary);*/
	
	public ModelAndView createEmployee(Employee employee){//can we make like this also
		
		service.addEmployee(employee);
		
		/*Generating Response*/
		ModelAndView mav=new ModelAndView("index.jsp");
		mav.setViewName("index.jsp");
		
		return mav;
		
	}
	
	@RequestMapping("/display-all")
	public ModelAndView displayAllEmployees() {
		//resolving Request
		List<Employee> emps=service.fetchAllEmployees();
		
		/*Generating Response*/
		ModelAndView mav=new ModelAndView();
		mav.setViewName("view-all.jsp");
		mav.addObject("employeeList", emps);
		return mav;
	}
	
	@RequestMapping("/find-by-id")
	public ModelAndView displayEmployeeById(int id) {
		//resolving Request
		Employee emp=service.fetchEmployee(id);
		
		/*Generating Response*/
		ModelAndView mav=new ModelAndView();
		mav.setViewName("update.jsp");
		mav.addObject("employeeObject", emp);
		return mav;
		
		
	}
	
	@RequestMapping("/update")
	public ModelAndView updateEmployee(Employee employee) {
		//resolving Request
		
		service.modifyEmployee(employee);
		
		
//		Generating Response
				
		return displayAllEmployees();
		
	}

     @RequestMapping("/delete-by-id")
	public ModelAndView deleteEmployeeDetails(int id) {
		
		//Resolving request
		service.deleteEmployeeById(id);
		
//		Generating Response
		
		return displayAllEmployees();
	}
	
	
}
