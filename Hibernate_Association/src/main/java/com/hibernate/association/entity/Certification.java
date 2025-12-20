package com.hibernate.association.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Certification")
public class Certification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Certificate_Id")
	private Integer cer_ID;
	
	@Column(name = "Certifivcate_name",length = 40)
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL,mappedBy = "cert") //mappby="cert" property from list of Certification in student class
	List<Student> students;

	public Certification(Integer cer_ID, String name, List<Student> students) {
		super();
		this.cer_ID = cer_ID;
		this.name = name;
		this.students = students;
	}

	public Certification() {

	}

	@Override
	public String toString() {
		return "Certification [cer_ID=" + cer_ID + ", name=" + name + ", students=" + students + "]";
	}

	public Integer getCer_ID() {
		return cer_ID;
	}

	public void setCer_ID(Integer cer_ID) {
		this.cer_ID = cer_ID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}
	

	public void Addstudents(Student s) {
		students.add(s);
	}
	

}
