package com;

import java.util.ArrayList;

import java.util.List;

import javax.persistence.*;

public class MainClass {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		try {
			passenger p = new passenger();
			p.setName("giri");
			p.setAge(22);
			p.setEmail("giri@gmail.com");
			p.setPhone(8939170870L);
			
			passenger p1 = new passenger();
			p1.setName("shyam");
			p1.setAge(23);
			p1.setEmail("shyam@gmail.com");
			p1.setPhone(8939170810L);
		
			passenger p2 = new passenger();
			p2.setName("naveen");
			p2.setAge(25);
			p2.setEmail("naveen@gmail.com");
			p2.setPhone(8754477875L);
			
			List<passenger> l = new ArrayList<passenger>();
			l.add(p);
			l.add(p1);
			l.add(p2);
			
			train t = new train();
			t.setTno(3456);
			t.setTname("mumbai express");
			t.setTiming("10am");
			t.setDepartment("chennai");
			t.setArrival("mumbai");
			t.setPass(l);
			
			et.begin();
			em.persist(p);
			em.persist(p1);
			em.persist(p2);
			em.persist(t);
			et.commit();
			
			System.out.println("Data Saved");
		} catch (Exception e) {
			// TODO: handle exception
			et.rollback();
		}
	}
}