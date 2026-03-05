package com.klu.autowired;

public class Student {
	
	private Course course;
	
	public void setCourse(Course course)
	{
		this.course = course;
	}
	
	public void display()
	{
		System.out.println("Course: " + course.getCourseName());
	}
}
