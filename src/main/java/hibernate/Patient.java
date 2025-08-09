package hibernate;

import java.util.*;

import javax.persistence.Entity;
import javax.persistence.Id;
@Entity
public class Patient {
	@Id
	int id;
	String name;
	String city;
	int age;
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
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Patient(int id, String name, String city, int age) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.age = age;
	}
	public Patient() {
		super();
	}
	@Override
	public String toString() {
		return "patient [id=" + id + ", name=" + name + ", city=" + city + ", age=" + age + "]";
	}
	

}
