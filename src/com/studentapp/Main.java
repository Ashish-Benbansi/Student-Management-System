package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/*
 KeyPoints:
 Whenever we are creating object 3 things are bound to happen:
 1)Class will be loaded in the memory
 2)Instance Variable will be created 
 3)Constructor will be called
 
 Object will always created in Heap Memory
 
 Static variables can be accessed in static method
 */

public class Main {

	private static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {

		System.out.println("*************** Student Management System ***************");
		
		studentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while (true) {
			System.out.println("********** Welcome **********");
			
			System.out.println("Select an option");
			System.out.println("1. Register the Student: ");
			System.out.println("2. Find Student with studentId: ");
			System.out.println("3. List all Student Information: ");
			System.out.println("4. List Student Information in Sorted Order: ");
			System.out.println("5. Exit: ");
			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid option selected!.... Enter between 1 to 5");
			}

		}
		//Student result = findStudentById("S-16");
	    //System.out.println("Result" + result);
		//sortByName();
	}

//	private static Student findStudentById(String string) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	private static void exit() {
		System.out.println("Good Bye !!");
		System.exit(0);
	}

	private static void printAllStudentData() {
		
	     if(studentList.size() > 0) {
	    	 
		        System.out.println("---------------- Printing All Student Data ----------------");
                for(Student student:studentList) {
        	    student.printStudentInfo();
             }
             System.out.println("------------- *************************** -------------");
	     }
	     else {
	    	 System.err.println("Student List is Epty !! No Student Record is found");
	     }
	    
	}
	
	private static void findStudentById(Scanner scanner2) {
		
		Student studentFound = null;
        System.out.println("Enter the Student Id");
        String studentId = scanner2.next();
        
		try {

			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + scanner2 + " not found");
		}
	       studentFound.printStudentInfo();
	}

	private static void enrollStudent(Scanner scanner2) {
		// TODO Auto-generated method stub

		System.out.println("Enter Student Name:");
		String studentName = scanner2.next();

		System.out.println("Enter Student Age:");
		int studentage = scanner2.nextInt();

		System.out.println("Enter Student Id:");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentage, studentId);
		studentList.add(newStudent);
		while (true) {
			System.out.println("Enter the Course to be enrolled..Type Done to exit");
			String courseName = scanner2.next();

			if (courseName.equalsIgnoreCase("done")) {
				break;// exit from the loop you will use break
			}
			newStudent.enrollCourse(courseName);

			// System.out.println("Enrolled to the course!!");
		}

		newStudent.printStudentInfo();
	}

	private static void sortByName() {

		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		/*
		 * Comparator<Student> studentNameComparator = new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) { return
		 * o1.getName().compareTo(o2.getName()); }
		 * 
		 * };
		 */

		Collections.sort(studentList, studentNameComparator);
		printAllStudentData();
	}

	public static Student findStudentById(String studentId) {

		Student result = null;

		try {

			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId+ " not found");
		}
		return result;
	}

}
