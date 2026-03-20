package com.packg.model;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class EmpDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e = new Employee();
		e.setEid(4);
		e.setName("Kajal");
		e.setCity("Pune");

		Configuration cfg = new Configuration();
		cfg.configure("Hibernate.cfg.xml");
		System.out.println("Hibernate configuration loaded");
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		Transaction ts = session.beginTransaction();
		//session.persist(e);
		//session.merge(e);
		Employee emp=session.find(Employee.class, 5);
		System.out.println(emp);
		
		session.remove(emp);
		
		//to save- session.persist(obj); to update- session.merge(obj); to delete- session.remove(obj) 
		//to get- session.find(class, id), session.byId(class,id)
		ts.commit();
		session.close();
		sf.close();

	}

}
