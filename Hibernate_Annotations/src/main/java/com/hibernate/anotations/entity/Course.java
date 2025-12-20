


// Using JPA Annotations
package com.hibernate.anotations.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity    //marks this class as an entity & it is Mandatory
@Table(name = "Course_Details") 
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Course_ID")
	private Integer c_id;
	
	@Column(name = "Course_Title")
	private String title;
	
	@Column(name = "Course_Duration")
	private int duration;
	
	@Column(name = "Course_Fees")
	private int fees;
	
	
	public Course() {
		
	}

	public Course(Integer c_id, String title, int duration, int fees) {
		super();
		this.c_id = c_id;
		this.title = title;
		this.duration = duration;
		this.fees = fees;
	}

	public Integer getC_id() {
		return c_id;
	}

	public void setC_id(Integer c_id) {
		this.c_id = c_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public int getFees() {
		return fees;
	}

	public void setFees(int fees) {
		this.fees = fees;
	}

	@Override
	public String toString() {
		return "Course [c_id=" + c_id + ", title=" + title + ", duration=" + duration + ", fees=" + fees + "]";
	}
}
