package com;

import java.util.Scanner;

import javax.persistence.*;

public class Fetch_By_Name_Passenger {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createQuery("select p from passenger p where p.name = ?1");
		System.out.println("Enter the Passenger Name : ");
		String name = sc.next();
		q.setParameter(1, name);
		
		passenger p = (passenger) q.getSingleResult();
		System.out.println(p);
	}
}
