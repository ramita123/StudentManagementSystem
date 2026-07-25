package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
	static List<Student> studentList = new ArrayList<>();

	public static void main(String[] args) {
		
		
		while(true){
		
		System.out.println("*************************Student Management");
		Scanner s= new Scanner(System.in);
		System.out.println("Select an option");
		System.out.println("1.Register for a Student");
		System.out.println("2. Find Student with studentId");
		System.out.println("3.List all student information");
		System.out.println("4. List all student information in sorted order");
		System.out.println("5.Exit");
	int options=	s.nextInt();
	switch(options) {
	
	case 1-> 
			enrollStudent(s);
			
	
	case 2->
		findStudentById(s);
		
	case 3 -> 
	printAllStudentData();
	
	case 4-> 
	sortByName();
	
	case 5-> exit();
	
	default ->
	System.out.println("Invalid option is selected");
	
	}}}


	private static void exit() {
		// TODO Auto-generated method stub
		System.out.println("thank you !!!");
		System.exit(0);
	}


	private static void printAllStudentData() {
		// TODO Auto-generated method stub
		if(studentList.size()>0) {
		System.out.println("Print Student Information");
		for(Student student:studentList) {
			student.printStudentInfo();
			
		}
		}else {
			System.err.println("Student list is empty__________");
		}
	}


	private static void findStudentById(Scanner s) {
		System.out.println("Enter Student Id");
		String studentId=	s.next();
		Student studentFound = null	;
		try {
	 studentFound=	studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
				.orElseThrow(() -> new RuntimeException("Student is not  registered in the School system"));

		}catch(RuntimeException e) {
			System.out.println("Student with ID "+ studentId +" not found");
		}
		
		System.out.println("Student is found using with Id"+ studentId );
		
		
	}


	public static void enrollStudent(Scanner s) {
		System.out.println("Enter the student name");
		String studentName=	s.next();
		
		System.out.println("Enter the student age");
		int studentage=	s.nextInt();
		
		System.out.println("Enter the student id");
		String studentId=	s.next();
		
		Student student= new Student(studentName, studentage, studentId);
		studentList.add(student);
		while(true) {
		System.out.println("Enter the course to be enrolled.... Type Done to Exit");
		String courseName=	s.next();
		if(courseName.equalsIgnoreCase("done")) {
			break;
		}
		student.enrollCourse(courseName);
		
		}
		
		
	}


	public static Student findStudentById(String studentId) {
		Student student = null	;
		try {
	 student=	studentList.stream().filter(s -> s.getStudentId().equalsIgnoreCase(studentId)).findFirst()
				.orElseThrow(() -> new RuntimeException("Student is not  registered in the School system"));

		}catch(RuntimeException e) {
			System.out.println("Student with ID "+ studentId +" not found");
		}
		return student;
	}
	
	

	public static void sortByName() {
		Comparator<Student> studentComparatorByName= new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				
				return o1.getName().compareTo(o2.getName());
				//return o2.name.compareTo(o1.name);
				
			}
			
		};
			
			Collections.sort(studentList,studentComparatorByName);
			System.out.println(studentList);
			
		}
		
	}


