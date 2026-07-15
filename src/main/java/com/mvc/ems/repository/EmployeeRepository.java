package com.mvc.ems.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Repository;
import org.hibernate.Transaction;

import com.mvc.ems.model.Employee;

import org.hibernate.query.Query;
@Repository
public class EmployeeRepository {
	
	Configuration cfg=new Configuration()
			.configure()
			.addAnnotatedClass(Employee.class);
	SessionFactory sf = cfg.buildSessionFactory();
	
	public void saveEmployee(Employee employee) {
		Session session=sf.openSession();
		
		Transaction tran =session.getTransaction();
		tran.begin();
		
		session.save(employee);
		
		tran.commit();
		session.close();
		
	}

	public List<Employee> displayAllEmp() {
	 Session session=sf.openSession();
	 
	 Query<Employee> q=session.createQuery("FROM Employee");
	 List<Employee> emps=q.getResultList();
	 
	 session.close();
	 return emps;
		
		
	}

	public Employee displayById(int id) {
		 Session session=sf.openSession();
		 Employee employee=session.get(Employee.class,id);
		 
		 session.close();
		 return employee; 
		
	}
	public void updateEmployee(Employee employee) {
		Session session = sf.openSession();
		Transaction tran = session.getTransaction();
		tran.begin();
		
		session.update(employee);
		
		tran.commit();
		session.close();
		
	}



	public void removeEmployeeById(int id) {
		
		Session session = sf.openSession();
		Employee employee = session.get(Employee.class, id);
		Transaction tran = session.getTransaction();
		tran.begin();
		
		session.delete(employee);
		
		tran.commit();
		session.close();
	}

}
