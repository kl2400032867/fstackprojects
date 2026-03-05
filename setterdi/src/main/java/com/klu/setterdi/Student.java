package com.klu.setterdi;
import java.util.*;
public class Student {
	private int id;
    private double fee;
    private boolean active;

    // Wrapper classes
    private Integer age;
    private Double marks;

    // String
    private String name;

    // Array
    private String[] skills;

    // Collections
    private List<String> subjects;
    private Set<String> hobbies;
    private Map<String, Integer> semesterMarks;

    // Non-primitive
    private Course course;

    //Default constructor (MANDATORY for Setter DI)
    public Student() {
        System.out.println("Student object created");
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Double getMarks() {
		return marks;
	}

	public void setMarks(Double marks) {
		this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String[] getSkills() {
		return skills;
	}

	public void setSkills(String[] skills) {
		this.skills = skills;
	}

	public List<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}

	public Set<String> getHobbies() {
		return hobbies;
	}

	public void setHobbies(Set<String> hobbies) {
		this.hobbies = hobbies;
	}

	public Map<String, Integer> getSemesterMarks() {
		return semesterMarks;
	}

	public void setSemesterMarks(Map<String, Integer> semesterMarks) {
		this.semesterMarks = semesterMarks;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + "\n" + " fee=" + fee + "\n" + " active=" + active + "\n" + " age=" + age + "\n" + " marks=" + marks
				+ "\n" + " name=" + name + "\n" + " skills=" + Arrays.toString(skills) + "\n" + " subjects=" + subjects + "\n" + " hobbies="
				+ hobbies + "\n" + " semesterMarks=" + semesterMarks + "\n" + " course=" + course + "]";
	}
	
    
}
