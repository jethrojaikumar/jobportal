package hibernate;
import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
public class PhoneSim {

	
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("abc");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
//		Phone phone =new Phone(1,"samsang","8GB",256);
//		Sim sim1 = new Sim(1,"postpaid",400,phone);
//		Sim sim2 = new Sim(2,"prepaid",680,phone);
//		et.begin();
//		em.persist(sim1);
//		em.persist(sim2);
//		et.commit();
//		
		
		// find the sim
//		Sim s1=em.find(Sim.class,1);
//		System.out.println(s1);
//		
		
		
		
	System.out.println(em.find(Sim.class, 1));
		System.out.println(em.find(Phone.class, 1));
		
		
	}
}
