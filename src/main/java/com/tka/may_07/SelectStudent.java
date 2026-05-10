package com.tka.may_07;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SelectStudent {

	public static void main(String[] args) {
		Configuration cfgn = new Configuration();
		cfgn.configure();//hibernate.cfg.xml
		
		SessionFactory ssnFctry = cfgn.buildSessionFactory();
		
		Session ssn = ssnFctry.openSession();
		
		Student std = ssn.get(Student.class, 1);
		System.out.println("Student :- "+std);
		System.out.println("Thanks");
	}
}
