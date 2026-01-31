package com.springcore.standalone.collection;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Person {

	private List<String> friends;
	private Map<String, Integer> feeStructure;
	private Properties property;
	
	
	
	

	public Person(List<String> friends, Map<String, Integer> feeStructure, Properties property) {
		super();
		this.friends = friends;
		this.feeStructure = feeStructure;
		this.property = property;
	}

	public Properties getProperty() {
		return property;
	}

	public void setProperty(Properties property) {
		this.property = property;
	}

	public Person(List<String> friends, Map<String, Integer> feeStructure) {
		super();
		this.friends = friends;
		this.feeStructure = feeStructure;
	}

	public Map<String, Integer> getFeeStructure() {
		return feeStructure;
	}

	public void setFeeStructure(Map<String, Integer> feeStructure) {
		this.feeStructure = feeStructure;
	}

	public List<String> getFriends() {
		return friends;
	}

	public void setFriends(List<String> friends) {
		this.friends = friends;
	}

	public Person(List<String> friends) {
		super();
		this.friends = friends;
	}

	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Person [friends=" + friends + ", feeStructure=" + feeStructure + ", property=" + property + "]";
	}

}
