package com.hibernate.association.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Students_ID")
	private Integer stu_id;

	@Column(name = "Students_name", length = 40)
	private String name;

	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "StudentWithCertification", 
	joinColumns = {@JoinColumn(name = "Students_ID") }, //Foregin key column refering to the primary key of owining Table 
	inverseJoinColumns = { @JoinColumn(name = "Certificate_Id") })  //foreign key column refering to the primary key of Inverse Side table
	
	private List<Certification> cert;

	public Student(Integer stu_id, String name, List<Certification> cert) {
		super();
		this.stu_id = stu_id;
		this.name = name;
		this.cert = cert;
	}

	public Student() {

	}

	public Integer getStu_id() {
		return stu_id;
	}

	public void setStu_id(Integer stu_id) {
		this.stu_id = stu_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Certification> getCertifications() {
		return cert;
	}

	public void setCertifications(List<Certification> cert) {
		this.cert = cert;
		
		for(Certification currentcert:cert) {
			currentcert.Addstudents(this);
		}
	}

	public void AddCertificate(Certification cer) {
		cert.add(cer);
		
		cer.Addstudents(this);
	}

	@Override
	public String toString() {
		return "Student [stu_id=" + stu_id + ", name=" + name + ", certifications=" + cert + "]";
	}

}
