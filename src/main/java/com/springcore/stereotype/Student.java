package com.springcore.stereotype;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("std")
//@Scope("prototype")
public class Student {

	@Value("Deepak Patil")
	private String name;
	@Value("Malatwadi")
	private String city;

	@Value("#{addressList}")
	private List<String> addresses;

	public Student(String name, String city, List<String> addresses) {
		super();
		this.name = name;
		this.city = city;
		this.addresses = addresses;
	}

	public List<String> getAddresses() {
		return addresses;
	}

	public void setAddresses(List<String> addresses) {
		this.addresses = addresses;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", city=" + city + ", addresses=" + addresses + "]";
	}

}
