package hibernate;


import java.util.*;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Doctor {
	@Id
	int id;
	String name;
	long contact;
	@ManyToMany(cascade=CascadeType.ALL)
	List <Patient> patient;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public List<Patient> getPatient() {
		return patient;
	}
	public void setPatient(List<Patient> patient) {
		this.patient = patient;
	}
	public Doctor(int id, String name, long contact, List<hibernate.Patient> patient) {
		super();
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.patient = patient;
	}
	public Doctor() {
		super();
	}
	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", contact=" + contact + ", patient=" + patient + "]";
	}
	

}
