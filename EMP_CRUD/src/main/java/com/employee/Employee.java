package com.employee;

public class Employee {

	private int id;
	private String ename;
	private String designation;
	private int salary;
	
	public Employee() {
		
	}

	public Employee(int id, String ename, String designation, int salary) {
		super();
		this.id = id;
		this.ename = ename;
		this.designation = designation;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return  id + " " + ename + " " + designation + " " + salary;
		
	}
	
	
	
}
