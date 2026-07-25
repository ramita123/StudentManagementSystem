package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {

		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<>();
		}
	}
	
	public String getName() {
		return name;
	}
	
	public String getStudentId() {
		return studentId;
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {

			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to" + course + " successfully");
			} else {
				System.err.println("Student is already enrolled for this course");
			}
		}
	}

	public void printStudentInfo() {

		System.out.println(
				"Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]");
	}

	public boolean validateAge(int age) {
		if (age < 21 && age >= 10) {

			return true;
		} else {
			throw new RuntimeException("Student age is not valid");
		}
	}

	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern patternName = Pattern.compile(nameRegex);
		Matcher nameMatcher = patternName.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name !! please enter alphabets only");
			return false;
		}
	}

	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentMatcher = studentIdPattern.matcher(studentId);
		if (studentMatcher.matches()) {
			return true;

		} else {
			System.err.println("Invalid student id !! use the format e.g. S-123");
			return false;
		}

	}

	public boolean validateCourseName(String courseName) {
		if (courseName.equalsIgnoreCase("Java") || courseName.equalsIgnoreCase("DSA")
				|| courseName.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid Course name !! Please select course from List !! Java, DSA,DevOPs");
			return false;
		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

}
