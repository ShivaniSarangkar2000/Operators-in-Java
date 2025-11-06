package oppackage;

public class ArithEx1 {

	public static void main(String[] args) {
		int num1 = 25;
		int num2 = 100;
		float num3 = 50.2f;
		long num4 = 1234;
		int max = 2147483647; // max value of int type can store
		System.out.println("max = " + max);
		// int max1 = 2347483648 ; //The literal 2347483648 of type int is out of range
		int sum = num1 + num2; // 125
		System.out.println("num1 + num2 =" + sum);
		int sum2 = (int) (num1 + num3); // explicit type casting
		System.out.println("sum2=" + sum2); // 75
		System.out.println("num1 + num3= " + (num1 + num3)); // implicit type casting of float 75.2
		float sum3 = num1 + num3; // implicit
		System.out.println("sum3=" + sum3); // 75.2f
		int x1 = (int) (num1 * num3); // implicit type casting to int
		System.out.println("x1=" + x1); // 1255 int type
		System.out.println(num1 * num3); // 1255.0 float type
		int sub1 = num1 -num2;
		System.out.println("sub1="+ sub1);  //-75 int type
		System.out.println("sub2=" + (num3-num1)); //25.2 float type
		int sub3 = (int)(num1-num3);
		System.out.println("sub3="+sub3); // -25 int type cast to int
		System.out.println("num1 + num4="+ (num1 + num4)); //1259 long type
		int sum4 = (int)(num1+num4);
		System.out.println("sum4="+sum4);  //1259 int type
	}
}
