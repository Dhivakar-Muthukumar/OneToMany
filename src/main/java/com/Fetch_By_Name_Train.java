package com;

import java.util.Scanner;

import javax.persistence.*;

public class Fetch_By_Name_Train {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createQuery("select t from train t where t.tname = ?1");
		System.out.println("Enter the Train Name : ");
		String tname = sc.next();
		q.setParameter(1, tname);
		
		train tr = (train) q.getSingleResult();
		System.out.println(tr);
	}
}