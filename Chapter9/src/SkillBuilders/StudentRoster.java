package SkillBuilders;

import java.util.Scanner;

public class StudentRoster {

	public static void main(String[] args) {
	
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter number of students: ");
		int numStudents = input.nextInt();
		
		input.nextLine();
		
		String[] students = new String[numStudents];
		for(int i = 0; i < numStudents; i++)
		{
			System.out.println("Enter student name: ");
			students[i] = input.nextLine();
		}
		
		System.out.println("Student Roster: ");
		
		for (int i = 0; i < numStudents; i++)
		{
			System.out.println(students[i]);
		}

	}

}
