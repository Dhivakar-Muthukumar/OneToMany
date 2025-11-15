package com;

import java.util.List;

import javax.persistence.*;

public class AddPassenger {
	
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		train t = em.find(train.class, 3456);
		
		if (t!=null) {
			
			
			List<passenger> l = t.getPass();
			
			passenger p1 = new passenger();
			
			p1.setName("dhiva");
			p1.setAge(23);
			p1.setEmail("dhiva@gmail.com");
			p1.setPhone(8840826547l);
			
			l.add(p1);
			et.begin();
			em.persist(p1);
			em.merge(t);
			et.commit();
			
			System.out.println("Passanger Added");
			
		}
		else {
			System.out.println("train not Found");
		}
		
	}

}
