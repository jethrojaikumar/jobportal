package hibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Mainclass {
public static void main(String[]args) {
	
	EntityManagerFactory emf =Persistence.createEntityManagerFactory("abc");
	EntityManager em =emf.createEntityManager();
	EntityTransaction et =em.getTransaction();
	
//	Student stu = new Student(3,"bob", "bob@gmail.com",99);
//	
//	et.begin();
//	em.persist(stu);
//	et.commit();
//	
	
//	Student stu = em.find(Student.class, 2);
//	
//	System.out.println(stu);
	
	Student stu = em.find(Student.class, 3);
	stu.setPercentage(80);
	et.begin();
	
	et.commit();
//	!	1.Insert Data
//Student stu=new Student(1, "Raja","Raja@1234gmail.com", 90);
//	Student stu=new Student(2, "smith","smith@1234gmail.com", 80);
//	Student stu=new Student(3, "steve","steve@1234gmail.com", 70);
//	et.begin();
//	em.persist(stu);
//	et.commit();
	
//!	2.Find Object
//	Student stu=em.find(Student.class, 2);
//	System.out.println(stu);
	
	
//	3.Delete Object
//	Student stu=em.find(Student.class, 3);
//	et.begin();
//	em.remove(stu);
//	et.commit();
	
//	4.update object data
//	Student stu=em.find(Student.class, 2);
//	System.out.println(stu);
//	stu.setPercentage(85);
//	et.begin();
//	em.merge(stu);
//	et.commit();
//	
	
	
	

}
}
