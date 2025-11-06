package oppackage;

public class ByteEx {

	public static void main(String[] args) {
		byte a1 = 127;
		System.out.println("a1=" + a1); //a1=127

		byte a2 = (byte)128;
		System.out.println("a2=" + a2);  //a2=-128
		
		byte a3 = (byte)255;
		System.out.println("a3=" + a3); //a3=-1
		
		byte x1 = 121;
		byte y1 = 49;
		
				
		byte sum1 = (byte)(x1+y1); //explicit type cast
		System.out.println("sum1 =" + sum1);  //sum1 =-86 byte type 
		System.out.println("SUM of x1 & x2=" + (x1+y1));  //SUM of x1 & x2=170 implicit type cast 170 int type
		
		byte z1 = (byte)175; //explicit type cast
		System.out.println("z1 =" + z1);  //z1 =-81
		
		int n1 = 253;
		int n2 = 122;
		int sum2 = n1 + n2;
		System.out.println("sum of n1 + n2 is =" + sum2); //sum of n1 + n2 is =375
		
		byte sum3 = (byte) sum2; //explicit type cast of 375
		System.out.println(sum3);  //119
	} 

}
