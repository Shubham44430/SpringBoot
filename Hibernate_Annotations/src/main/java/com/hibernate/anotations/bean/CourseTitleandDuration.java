package com.hibernate.anotations.bean;

public class CourseTitleandDuration {
	private String course_title;
	private int course_duration;
	
	public CourseTitleandDuration() {
		
	}

	public CourseTitleandDuration(String course_title, int course_duration) {
		super();
		this.course_title = course_title;
		this.course_duration = course_duration;
	}

	public String getCourse_title() {
		return course_title;
	}

	public void setCourse_title(String course_title) {
		this.course_title = course_title;
	}

	public int getCourse_duration() {
		return course_duration;
	}

	public void setCourse_duration(int course_duration) {
		this.course_duration = course_duration;
	}

	@Override
	public String toString() {
		return "CourseTitleandDuration [course_title=" + course_title + ", course_duration=" + course_duration + "]";
	}
}


