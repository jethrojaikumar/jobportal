package hibernate;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.*;
@Entity
public class Driver {
	
	@Id
	private int id ;
	private String name;
	private long contant;
	
	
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
	public long getContant() {
		return contant;
	}
	public void setContant(long contant) {
		this.contant = contant;
	}
	public Driver(int id, String name, long contant) {
		super();
		this.id = id;
		this.name = name;
		this.contant = contant;
	}
	public Driver() {
		super();
	}
	@Override
	public String toString() {
		return "Driver [id=" + id + ", name=" + name + ", contant=" + contant + "]";
	}
}
