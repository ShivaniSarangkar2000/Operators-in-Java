package oppackage;

public class Arithex2 {

	public static void main(String[] args) {
		int num1 = 30;
		int num2 = 6;
		int num3 = 8;
		float num4 = 2.5f;
		byte num5 = 10;
		System.out.println("num1/num2=" + num1 / num2); // int 5 num1/num2=5
		System.out.println("num1/num3=" + num1 / num3); // int 3 num1/num3=3
		System.out.println("num1/num4=" + num1 / num4); // float 12.0 num1/num4=12.0

		int x = (int) (num1 / num4);
		System.out.println("num1/num2=" + x); // int type 12 //num1/num2=12

		System.out.println("num1%num2=" + num1 % num2); // num1%num2=0
		System.out.println("num1%num3=" + num1 % num3); // num1%num3=6
		System.out.println("num1%num4=" + num1 % num4); // num1%num4=0.0
		System.out.println("num1%num5=" + num1 % num5); // num1%num5=0

		char c = 'A'; // ASCII OF A=65
		char d = '2'; // ASCII of 2=50
		System.out.println("c/d=" + (c / d)); // c/d=1 65/50
		System.out.println("c%d=" + (c % d)); // c%d=15 65%50
		System.out.println("c*d=" + (c * d));// c*d=3250
		System.out.println("c+d=" + (c + d));// c+d=115
		System.out.println("c-d=" + (c - d)); // c-d=15

	}

}
