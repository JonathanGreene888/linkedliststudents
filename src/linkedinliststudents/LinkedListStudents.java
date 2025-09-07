package linkedinliststudents;
import java.util.InputMismatchException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class LinkedListStudents {

	public static void main(String[] args) {

		LinkedList<Student> students = new LinkedList<Student>();
		Scanner scnr = new Scanner(System.in);
		String addingStudents = "yes";
	
		//** Decides if we want to add another student */
		while(addingStudents.equals("yes")) {	
			
			double studentGpa = 0.0;
			System.out.println("Please enter student name");
			String studentName = scnr.nextLine().toLowerCase();
			System.out.println("Please enter student address");
			String studentAddress = scnr.nextLine().toLowerCase();
			
	        boolean validGpa = false;
	        while (!validGpa) {
	            System.out.println("Please enter student gpa such as 3.5");
	            try {
	                studentGpa = scnr.nextDouble();
	                validGpa = true;
	            } catch (InputMismatchException e) {
	                System.out.println("Incorrect input entered: Please enter a double value for gpa.");
	                scnr.next();
	            }
	        }
	
	        	scnr.nextLine();
				Student newStudent = new Student(studentGpa, studentName, studentAddress);
				students.add(newStudent);
				System.out.println("Would you like to add a student? enter yes or no");
				addingStudents = scnr.nextLine().toLowerCase();
		}
		//** closes the scanner */ 	
		scnr.close();
		
		//** Sort the list by name *\
        Collections.sort(students, Comparator.comparing(Student::getName));
        
        //** name of the file */
        String fileName = "sorted_students.txt";
        System.out.println("Attempting to write to: " + fileName);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
        	for (Student student : students) {
     		   writer.write("Student Name: " + student.getName() + ", Address: " + student.getAddress() + ", GPA: " + student.getGPA());
     		   writer.newLine();
        	}
            System.out.println("Successfully wrote to file.");
        } catch (IOException err) {
            System.err.println("An error occurred while writing to the file: " + err.getMessage());
            err.printStackTrace();
        }
	}
}
