package Homework;

import java.util.Scanner;

public class TestPrime {

	public static void main(String[] args) {
		// check prime or not
		Scanner sc = new Scanner(System.in);

		Prime pr = new Prime();

		System.out.println("Enter a number to check it is prime or not");
		int number = sc.nextInt();
		pr.isPrime1(number);

	pr.isPrime2(number);

		pr.isPrime3(number);
pr.isPrime4(number);
		////
pr.isPrime5(number);

pr.isPrime6(number);

//		String p1 = pr.isPrime1(num1);
//		System.out.println(p1);
//
//		System.out.println("Enter a number to check it is prime or not");
//		int num2 = sc.nextInt();
//		String p2 = pr.isPrime1(num2);
//		System.out.println(p2);
//
//		System.out.println("Enter a number to check it is prime or not");
//		int num3 = sc.nextInt();
//		String p3 = pr.isPrime1(num3);
//		System.out.println(p3);
//
//		System.out.println("Enter a number to check it is prime or not");
//		int num4 = sc.nextInt();
//		String p4 = pr.isPrime1(num4);
//		System.out.println(p4);

	}

}
