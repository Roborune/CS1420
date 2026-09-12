package assign03;

import java.io.File;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class GradeCalculatorOG {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		File grades = new File("");

		double exam;
		double lab;
		double weeklyQuiz;
		double assignmentAverage = 0;
		int[] assignments;

		while (true) {
//					GradeScope didn't like this :(

//				// Repeatedly asks for file name ends when file found
//			System.out.println("Please insert file name: ");
//			while (true) {
//				String fileName = scanner.nextLine();
//				grades = new File(fileName);
//				if (grades.exists()) {
//					break;
//				}
//				System.out.println("File not found, please try again: ");
//			}
//			System.out.println("File found!");

			try { //  src/assign03/grades.txt
				System.out.println("Please insert file name: ");
				String fileName = scanner.nextLine();
				grades = new File(fileName);
			} catch (Exception e) {
				System.out.println("error: " + e.getMessage());
				System.out.println("WHYYYYY");
			}

			// reading file / checking contents / setting variables up
			Scanner read;
			try {
				read = new Scanner(grades);
				exam = read.nextDouble();
				lab = read.nextDouble();
				weeklyQuiz = read.nextDouble();

				// combines assignments / assignment average
				int assignmentCount = read.nextInt();
				assignments = new int[assignmentCount];
				for (int i = 0; i < assignments.length; i++) {
					assignments[i] = read.nextInt();
					assignmentAverage += assignments[i];
				}
				assignmentAverage /= assignmentCount;
				// Exit "while loop" to finish code
				read.close();
				break;

			} catch (IOException e) {
				System.out.println("error: " + e.getMessage());
				System.out.println("error occured please try again.");
			} catch (NoSuchElementException e) { // If file has no information
				System.out.println("error: " + e.getMessage());
				System.out.println("error occured please try again.");
			}

		}

		/*
		 * 
		 * Computing & printing
		 * 
		 */

		int lowAssignment = 0;
		int highAssignment = 0;
		int zeroPointsAmount = 0;

		// Calculating Highest and lowest + amount of 0 point assignments
		for (int i = 0; i < assignments.length; i++) {
			if (assignments[i] > highAssignment || i == 0) {// highest
				highAssignment = assignments[i];
			}
			if (assignments[i] < lowAssignment || i == 0) { // lowest
				lowAssignment = assignments[i];
			}
			if (assignments[i] == 0) { // gathering amount of 0 assignments
				zeroPointsAmount++;
			}

		}

		// using amount of 0 point assignments to then store in an array (this makes
		// sure you can have as many as you want)
		int[] zeroPoints = new int[zeroPointsAmount];
		int countUp = 0;
		for (int i = 0; i < assignments.length; i++) {
			if (assignments[i] == 0) { // Putting assignments with 0 points in an array
				zeroPoints[countUp] = (i);
				countUp++;
			}
		}

		// Course Grade / Calculating score
		double courseGrade = ((exam * .45) + (lab * .1) + (weeklyQuiz * .1) + (assignmentAverage * .35));

		// Grades letters
		char gradeLetter = 'Z';
		String gradeExtra = "";

		if (courseGrade < 60.0) {
			gradeLetter = 'E';
		}
		if (courseGrade >= 60.0) {
			gradeLetter = 'D';
		}
		if (courseGrade >= 70.0) {
			gradeLetter = 'C';
		}
		if (courseGrade >= 80.0) {
			gradeLetter = 'B';
		}
		if (courseGrade >= 90.0) {
			gradeLetter = 'A';
		}

		// Letter add-on
		// so I don't have to add like 3x as many if statements
		if ((courseGrade % 10) <= 3) {
			gradeExtra = "-";
		}
		if ((courseGrade % 10) >= 7 && courseGrade <= 93) {
			gradeExtra = "+";
		}

		// Printing
		System.out.printf("Average assignment score: %.2f\n", assignmentAverage);
		System.out.print("0 points on assignment(s):");
		for (int i = 0; i < zeroPoints.length; i++) {
			System.out.print(" " + zeroPoints[i]);
		}
		if (zeroPoints.length == 0) {
			System.out.print(" None");

		}
		System.out.println("\nHighest assignment score: " + highAssignment);
		System.out.println("Lowest assignment score: " + lowAssignment);
		System.out.printf("Course grade (numeric): %.2f\n", courseGrade);
		System.out.println("Course grade (letter): " + gradeLetter + gradeExtra);

		scanner.close();

	}

}
