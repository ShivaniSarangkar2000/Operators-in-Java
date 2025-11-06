package Homework;

import java.util.Scanner;

public class TableOfNumber {

	public static void main(String[] args) {
		// Table of dynamic number
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to print its table");
		int number = sc.nextInt();
		System.out.println("Multiplication table of " + number + ":");
		for (int i = 1; i <= 10; i++) {
			System.out.println(number + "x" + i + "=" + (number * i));
		}
		sc.close();

	}
}