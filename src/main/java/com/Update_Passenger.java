package com;

import java.util.Scanner;

import javax.persistence.*;

public class Update_Passenger {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		System.out.println("Enter the Id : ");
		int id = sc.nextInt();
		
		passenger p = em.find(passenger.class, id);
		
		if (p != null) {
			System.out.println("Enter the Name : ");
			String name = sc.next();
			p.setName(name);
			
			et.begin();
			em.merge(p);
			et.commit();
			
			System.out.println("Data Updated");
		}
		else {
			System.out.println("Train not found");
		}
	}
}
