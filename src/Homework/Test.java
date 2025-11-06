package Homework;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
	Questions obj = new Questions();
		Scanner sc = new Scanner(System.in);
		
		//meth1
//		System.out.println("Enter count for fibonacci series: ");
//		int count= sc.nextInt();
//		System.out.println("fibonacci series");
//		obj.fib(count);
		
		//meth2
		System.out.println("enter number :");
		int n = sc.nextInt();
		obj.fibo(n);
	
		//meth3
		System.out.println("Enter first number : ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter second number : ");
		int num2 = sc.nextInt();
		
		System.out.println("Enter how many  number you want to print : ");
		int num = sc.nextInt();
		
		obj.printSeries(num1, num2, num);
		
		//meth4
	//	obj.print();
		sc.close();
		
	}
}