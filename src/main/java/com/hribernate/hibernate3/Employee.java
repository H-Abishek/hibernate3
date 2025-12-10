package com.hribernate.hibernate3;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="employee")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int idEmp;
	@Column
	String email;
	@Column
	int roll;
	@Column
	int mark;
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String email, int roll, int mark) {
		super();
		this.email = email;
		this.roll = roll;
		this.mark = mark;
	}

	public Employee(int idEmp, String email, int roll, int mark) {
		super();
		this.idEmp = idEmp;
		this.email = email;
		this.roll = roll;
		this.mark = mark;
	}

	public int getIdEmp() {
		return idEmp;
	}

	public void setIdEmp(int idEmp) {
		this.idEmp = idEmp;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public int getMark() {
		return mark;
	}

	public void setMark(int mark) {
		this.mark = mark;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, idEmp, mark, roll);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(email, other.email) && idEmp == other.idEmp && mark == other.mark && roll == other.roll;
	}

	@Override
	public String toString() {
		return "Employee [idEmp=" + idEmp + ", email=" + email + ", roll=" + roll + ", mark=" + mark + "]";
	}
	
	
	
	
}
