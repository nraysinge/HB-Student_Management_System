package com.tka.may_07;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertStudent {

	public static void main(String[] args) {
		Configuration cfgn = new Configuration();
		cfgn.configure();//hibernate.cfg.xml
		
		SessionFactory ssnFctry = cfgn.buildSessionFactory();
		
		Session ssn = ssnFctry.openSession();
		
		Transaction tx = ssn.beginTransaction();
		
		Student std = new Student(1, "Sonya", "10th", 16, "Pune", 10000);
		
		ssn.save(std);
		System.out.println("Data enterd");
		tx.commit();
		System.out.println("Data Save in database");
	}
}
