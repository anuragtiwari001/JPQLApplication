package com.AnuragIT.test;

import java.util.List;

import com.AnuragIT.dao.EmployeeDAO;
import com.AnuragIT.dao.impl.EmployeeDAOImpl;
import com.AnuragIT.entity.EmployeeEntity;

public class Tester {
	public static void main(String[] args) {
		EmployeeDAO dao = new EmployeeDAOImpl();
		
		
		//Selecting  a single Employee
		EmployeeEntity emp = dao.fetchEmployeeById(1);
		System.out.println(emp);
		
		
		
		//Selecting all employees
		List<EmployeeEntity> lst = dao.fetchEmployees();
		lst.forEach(System.out::println);	
		
		
		//selecting Names and Slaries 
		List<Object[]> lst1 = dao.fetchNamesAndSalaries();
		lst1.forEach(obj -> {System.out.println(obj[0]+" , " + obj[1]);
		});
		 
		 
	}
 
}




