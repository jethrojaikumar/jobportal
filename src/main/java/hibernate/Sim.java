package hibernate;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import java.util.*;
@Entity
public class Sim {

	@Id
	int id;
	String type;
	double cost;
	@ManyToOne (cascade= CascadeType.ALL)
	Phone phone;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public Phone getPhone() {
		return phone;
	}
	public void setPhone(Phone phone) {
		this.phone = phone;
	}
	@Override
	public String toString() {
		return "Sim [id=" + id + ", type=" + type + ", cost=" + cost + ", phone=" + phone + "]";
	}
	public Sim(int id, String type, double cost, Phone phone) {
		super();
		this.id = id;
		this.type = type;
		this.cost = cost;
		this.phone = phone;
	}
	public Sim() {
		super();
	}
	
}
