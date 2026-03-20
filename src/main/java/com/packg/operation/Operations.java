package com.packg.operation;

import java.util.Scanner;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import com.packg.model.Employee;

public class Operations {
	Employee e;
	Scanner sc=new Scanner(System.in);
	Configuration cfg=new Configuration();
	SessionFactory sf ;
	Session session ;
	Transaction ts ;
	
	public void saveEmp() {
		cfg.configure("Hibernate.cfg.xml");
		sf = cfg.buildSessionFactory();
		session = sf.openSession();
		System.out.println("how many Employees you want to add?");
		int n= sc.nextInt();
		for(int i=1; i<=n;i++) {
			ts = session.beginTransaction();
			System.out.println("enter employee "+n+" details.");
			e=new Employee();
			System.out.println("id=");
			e.setEid(sc.nextInt());
			System.out.println("name=");
			e.setName(sc.next());
			System.out.println("city=");
			e.setCity(sc.next());
			System.out.println("mobile_no");
			e.setMobile_no(sc.nextLong());
			session.persist(e);
			ts.commit();			
		}
		session.close();
		sf.close();	
	}
	
	public void updateEmp() {
		cfg.configure();
		sf = cfg.buildSessionFactory();
		session = sf.openSession();
		ts = session.beginTransaction();
		e=new Employee();
		System.out.println("Enter the eid that you want to update.");
		e.setEid(sc.nextInt());
		System.out.println("enter the name");
		e.setName(sc.next());
		session.merge(e);
		ts.commit();
		session.close();
		sf.close();	
	}
	
	public void deleteEmp() {
		cfg.configure("Hibernate.cfg.xml");
		sf = cfg.buildSessionFactory();
		session = sf.openSession();
		ts = session.beginTransaction();
		e=new Employee();
		System.out.println("Enter the eid that you want to delete.");
		e.setEid(sc.nextInt());
		session.remove(e);
		ts.commit();
		session.close();
		sf.close();	
	}
	
	public void getEmp() {
		cfg.configure("Hibernate.cfg.xml");
		sf = cfg.buildSessionFactory();
		session = sf.openSession();
		System.out.println("The details of Employees.");
		System.out.println("id");
		int id=sc.nextInt();
		e=session.find(Employee.class,id);
		System.out.println(e);
		session.close();
		sf.close();	
		/*
		 * List<Integer> ids= List.of(101,202,303,404); List<Employee>
		 * list=session.findMultiple(Employee.class, ids);
		 */
	}
	
	public void getbyIDEmp() {
		cfg.configure("Hibernate.cfg.xml");
		sf = cfg.buildSessionFactory();
		session = sf.openSession();
	}


}
