package com.jsp;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Engine {
	@SequenceGenerator(name = "myengine",initialValue = 201,allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "myengine")
	 @Id
	private int id;
	private String ename;
	private String cc;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	@Override
	public String toString() {
		return "Engine [id=" + id + ", ename=" + ename + ", cc=" + cc + "]";
	}
	
	

}
