package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 KeyPoints:
 Variables which are going to be created inside the class and are Non-Static then those variables are called Instance variable
 If you create variables inside the class with Static keyword then they are class variables
 Attributes are always instance variables and always marked with private keyword(unless their is requirement)
 
 Here int age are primitive Data type their default value is 0
 whereas String name,String studentId,List are non-primitve data types the default values is null
 
 toString method is used to get one line description or status of instance variables
 
 How do you check whether a string is in certain format or not by using Regular expression..
 If you are going to have name in lower case we need to include this a-z
 its going to start with alphabet so to indicate that something is going to start with alphabet we need to add(^,[]) this "^[a-z]" sign
 ^-->Indicated it has to start with some alphabet between a-zA-Z..
 user can give values in any case i have to allow that(+) (//rahul Rahul RAHUL RaHUL)
 this indicate that it can start with any case
 \\s-->denotes white spaces are allowed
 + --> any no. of combination first name middle name ... like that
 $-->End with alphabet
 
 ArrayList is Non idempotent in nature which means in your array list you can have duplicates values or elements
 this. name,this.age.. etc is telling java go and refer instance variable
 */
public class Student {

	private String name; // Instance variables
	private int age; // Instance variables
	private String studentId; // Instance variables
	private List<String> courses; // Instance variables

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();// Initialization of Courses
		}
	}

	private boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-[0-9]+$";// "S-\\d+$
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.out.println("Invalid Student Id... Use the format Eg: S-1236");
		}
		return false;
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " Successfully!!");
			} else {
				System.err.println("Student is already enrolled to the course" + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("================ Student Information ================");
		System.out.println("Student Name:" + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id:" + studentId);
		System.out.println("Enrolled For:" + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation Methods
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age!! Student Age needs to be between 19 and 35");
			return false;
		}
	}

	public boolean validateName(String name) {
		// rahul Rahul RAHUL RaHUL Lokesh

		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!!! Please enter alphabets only");
			return false;
		}

	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid Course Name!! Please select Courses for the List!![Java,DSA,DevOps]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

}
