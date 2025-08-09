package hibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.*;
public class CarDriver {

	public static void main(String []args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("abc");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		Driver driver = new Driver(1,"madmax",987654321);
		Car car = new Car(1,"toyota",1750000,driver);
		
		
		et.begin();
		em.persist(car);
		em.persist(driver);
		et.commit();
//		
//		Car car1= em.find(Car.class,1);
//		System.out.println(car1);
//		
//		Driver driver1 =em.find(Driver.class,1);
//		driver1.setName("new_name");
//		
//		et.begin();
//		em.merge(driver1);
//		et.commit();
		
		
//		Car car2 =em.find(Car .class,1);
//		Driver cardriver =car1.getDriver();
//		
//		et.begin();
//		em.merge(cardriver);
//		et.commit();
//		
	}
	
}
