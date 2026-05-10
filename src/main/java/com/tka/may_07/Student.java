package com.tka.may_07;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Student {
	
	@Id
	int sid;
	String name;
	String standard;
	int age;
	String city;
	double fees;
	
	public Student() {
		super();
	}

	public Student(int sid, String name, String standard, int age, String city, double fees) {
		super();
		this.sid = sid;
		this.name = name;
		this.standard = standard;
		this.age = age;
		this.city = city;
		this.fees = fees;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", standard=" + standard + ", age=" + age + ", city=" + city
				+ ", fees=" + fees + "]";
	}
	
	
	
}
