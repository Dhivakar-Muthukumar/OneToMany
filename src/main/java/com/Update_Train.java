package com;

import java.util.Scanner;

import javax.persistence.*;

public class Update_Train {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		System.out.println("Enter the Train Number : ");
		int tnum = sc.nextInt();
		
		train t = em.find(train.class, tnum);
		
		if (t != null) {
			System.out.println("Enter the Train Name : ");
			String name = sc.next();
			t.setTname(name);
			
			et.begin();
			em.merge(t);
			et.commit();
			
			System.out.println("Data Updated");
		}
		else {
			System.out.println("Train not found");
		}
	}
}
