package com;

import java.util.List;

import javax.persistence.*;

public class Fetch_All {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q =  em.createQuery("select p from passenger p");
		List<passenger> l = q.getResultList();
		
		for (passenger pass : l) {
			System.out.println(pass);
		}
	}
}
