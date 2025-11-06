package Homework;

import java.util.Scanner;

public class Switchcase1 {

	public static void main(String[] args) {
		// Calculator
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first Number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second Number: ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter Your choice: 1 for +, 2 for -, 3 for * , 4 for / ");
		int choice = sc.nextInt();
		
		int result;
		
		switch (choice) {
		case 1:
			result = num1 + num2;
			System.out.println("Addition =" + result);
			break;
		case 2:
			result = num1 - num2;
			System.out.println("Subtraction =" + result);
			break;
		case 3:
			result = num1 * num2;
			System.out.println("Multiplication =" + result);
			break;
		case 4:
			result = num1 / num2;
			System.out.println("Division =" + result);
		break;
		default:
			System.out.println("Invalid choice");	
	}

	}
}
