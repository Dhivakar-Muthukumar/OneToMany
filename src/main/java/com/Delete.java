// My vs code comment
package com;

import java.util.Scanner;

import javax.persistence.*;

public class Delete {
	
	public static void main(String[] args) {
		
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dhiva");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter id");
		
		int id = s.nextInt();
		
		passenger p1 =em.find(passenger.class, id);
		
		if (p1!=null) {
			
			et.begin();
			
			em.remove(p1);
			
			et.commit();
			
			System.out.println("Data Deleted");
			
		}
		else {
			
			System.out.println("Data Not Found");
			
		}
	}

}
