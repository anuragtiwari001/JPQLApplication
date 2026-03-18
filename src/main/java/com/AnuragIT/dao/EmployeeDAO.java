package com.AnuragIT.dao;

import java.util.List;

import com.AnuragIT.entity.EmployeeEntity;

public interface EmployeeDAO {
	EmployeeEntity fetchEmployeeById(Integer empno);
	List<EmployeeEntity> fetchEmployees();
	List<Object[]> fetchNamesAndSalaries();
}

