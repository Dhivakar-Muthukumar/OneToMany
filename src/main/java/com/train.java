package com;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class train {
	@Id
	private int tno;
	private String tname;
	private String timing;
	private String department;
	private String arrival;
	
	@OneToMany
	private List<passenger> pass;
	
	public int getTno() {
		return tno;
	}
	public void setTno(int tno) {
		this.tno = tno;
	}
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
	}
	public List<passenger> getPass() {
		return pass;
	}
	public void setPass(List<passenger> pass) {
		this.pass = pass;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	@Override
	public String toString() {
		return "train [tno=" + tno + ", tname=" + tname + ", timing=" + timing + ", department=" + department
				+ ", arrival=" + arrival + ", pass=" + pass + "]";
	}
}
