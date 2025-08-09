package hibernate;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.*;
@Entity
public class Phone {
	@Id
	int id;
	String brand;
	String ram;
	double storage;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getRam() {
		return ram;
	}
	public void setRam(String ram) {
		this.ram = ram;
	}
	public double getStorage() {
		return storage;
	}
	public void setStorage(double storage) {
		this.storage = storage;
	}
	@Override
	public String toString() {
		return "Phone [id=" + id + ", brand=" + brand + ", ram=" + ram + ", storage=" + storage + "]";
	}
	public Phone(int id, String brand, String ram, double storage) {
		super();
		this.id = id;
		this.brand = brand;
		this.ram = ram;
		this.storage = storage;
	}
	public Phone() {
		super();
	}
	

}
