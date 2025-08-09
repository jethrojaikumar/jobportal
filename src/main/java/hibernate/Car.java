package hibernate;
import java.util.*;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Car {
	@Id
	private int id;
	 private String brand;
	 private double cost;
	 @OneToOne
	 private Driver driver;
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
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public Driver getDriver() {
		return driver;
	}
	public void setDriver(Driver driver) {
		this.driver = driver;
	}
	@Override
	public String toString() {
		return "Car [id=" + id + ", brand=" + brand + ", cost=" + cost + ", driver=" + driver + "]";
	}
	public Car(int id, String brand, double cost, Driver driver) {
		super();
		this.id = id;
		this.brand = brand;
		this.cost = cost;
		this.driver = driver;
	}
	public Car() {
		super();
	}
	
	
	
	}
	
	


