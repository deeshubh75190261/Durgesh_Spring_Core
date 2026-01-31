package com.springcore.autowired;

public class Employee {

	private Address address;

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
		System.out.println("Inside Set method : ");
	}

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
		return "Employee [address=" + address + "]";
	}

}
