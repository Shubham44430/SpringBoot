package com.hibernate.association.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Dept")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Dept_no")
	private Integer deptno;
	
	@Column(name = "Dept_name" , length = 40)
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "Dept_no")    //indicates foregn key column from employee table refreing to primary key of departmnet table
	private List<Employee> emp; 
	public Department() {
		// TODO Auto-generated constructor stub
	}

	public Department(Integer deptno, String name, List<Employee> emp) {
		super();
		this.deptno = deptno;
		this.name = name;
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Department [deptno=" + deptno + ", name=" + name + ", emp=" + emp + "]";
	}

	public Integer getDeptno() {
		return deptno;
	}

	public void setDeptno(Integer deptno) {
		this.deptno = deptno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Employee> getEmp() {
		return emp;
	}

	public void setEmp(List<Employee> emp) {         // add multiple employee at a time 
		this.emp = emp;
	}
	public void AddEmployee(Employee e) {           // add one employee at a time 
		emp.add(e);                           
	}
}
