package com.AnuragIT.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="emp")
public class EmployeeEntity {
	@Id
	@Column(name="EMPNO")
	private Integer empNumber;
	
	@Column(name="ENAME")
	private String empName;
	
	@Column(name="SAL")
	private Double salary;
	
	@Column(name="DEPTNO")
	private Integer deptNumber;
	
	public void setEmpNumber(Integer empNumber) {
		this.empNumber = empNumber;
	}
	public Integer getEmpNumber(){
		return empNumber;
	}
	
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpName() {
		return empName;
	}
	
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public Double getSalary() {
		return salary;
	}
	
	public void setDeptNumber(Integer deptNumber) {
		this.deptNumber = deptNumber;
	}
	public Integer getDeptNumber() {
		return deptNumber;
	}
	
	@Override
	public String toString() {
		return "EmployeeEntity [empNumber=" +empNumber+ ", empName=" +empName+ ", deptNumber=" + deptNumber + ", salary=" + salary + "]";
		
	}
}
