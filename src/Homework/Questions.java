package Homework;

public class Questions {


//Fibonacci Series
	
	//meth1
//	void fib(int n) {
//		int n1 = 0;
//		int n2 = 1;
//		int n3;
//		int i =0;
//		while(i<n) {
//			n3 = n1 + n2;
//			System.out.println(" " + n3);
//			n1 = n2;
//			n2=n3;
//			i++;
//		}
//	}
	//meth2
	void fibo(int n) {
		int a = 0;
		int b= 1;
		int  c = 0;
		if (a==0) {
			System.out.println(a);
			//System.out.println(b);
		}
		while (c<n)
		{
			c = a + b;
			System.out.println(c);
			a=b;
			b=c;
		}
	}
	
	public void printSeries(int num1, int num2, int num) {
		int first = num1;
		int second = num2;
		int number = num;
		int third = 0;
		System.out.println("Here is your fibonacci series : ");
		for(int i = 1 ; i <=number ; i++) {
			third = first + second;
			System.out.println(first + " ");
			first = second;
			second = third;
			
		}
	}
//meth4
	
	public void printSer(int x, int y) {
		int last = 0;
		while(x <=last);
		System.out.println(x + " ");
		int z = x + y;
		x = y;
		y = z;
		}
}
	


