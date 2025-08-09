package hibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.*;


public class DoctorPaitent {
	private static List<Patient> patient;

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("abc");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Patient  patient1 = new Patient(1,"jethro","chennai",21);
		Patient  patient2 = new Patient(2,"jaikumar","chennai",21);
		Patient  patient3= new Patient(3,"raja","chennai",22);
		
		Doctor doctor1 = new Doctor(11,"Alice",944528041,patient);
		Doctor doctor2 = new Doctor(22,"alex",917632331,patient);
		
		
		List<Patient> patients =Arrays.asList(patient1,patient2);
		doctor1.setPatient(patients);
		List<Patient> patientss =Arrays.asList(patient3,patient2);
		doctor2.setPatient(patientss);
		
		et.begin();
		em.persist(doctor1);
		em.persist(doctor2);
		et.commit();
		
		
		 em.close();
	        emf.close();
		
		
		
	}
}
