package com.springcore.autowired.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Employee {

//	@Autowired
//	@Qualifier("addre")
	private Address address;
	private String empname;
	private String empDept;

	public Employee(Address address, String empname, String empDept) {
		super();
		this.address = address;
		this.empname = empname;
		this.empDept = empDept;
	}

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public String getEmpDept() {
		return empDept;
	}

	public void setEmpDept(String empDept) {
		this.empDept = empDept;
	}

	public Address getAddress() {
		return address;
	}

//	@Autowired
//	@Qualifier("addre")
	public void setAddress(Address address) {
		this.address = address;
		System.out.println("Inside Set method : ");
	}

	@Autowired
	public Employee(Address address) {
		super();
		this.address = address;

		System.out.println("Inside Constructor : ");
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [address=" + address + ", empname=" + empname + ", empDept=" + empDept + "]";
	}
}