package hibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import java.util.*;
public class Employeeclass {
	public static void main(String[]args) {
		
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("abc");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
//		Employee e1=new Employee(1, "Raja","Raja@1234gmail.com", 90);
//	Employee e2=new Employee(2, "smith","smith@1234gmail.com", 80);
//	Employee e3=new Employee(3, "steve","steve@1234gmail.com", 70);
//	et.begin();
//	em.persist(e1);
//	em.persist(e2);
//	em.persist(e3);
//		et.commit();
		
		
		//2.Find Object
//	Employee e=em.find(Employee.class, 2);
//	System.out.println(e);
		
		
		//3.Delete Object
		Employee ee=em.find(Employee.class, 3);
		et.begin();
		em.remove(ee);
		et.commit();
	}
	}

	
