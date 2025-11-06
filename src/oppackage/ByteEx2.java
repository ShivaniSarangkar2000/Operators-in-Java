package oppackage;

public class ByteEx2 {

	public static void main(String[] args) {
		byte a1 = 12;
		byte a2 = 5;
		int mult = a1*a2;  //a1 * a2 =60 int type
		System.out.println("a1 * a2 =" + mult); 
		
		byte product = (byte)(a1*a2);
		System.out.println("product of byte a1*a2 =" + product); // a1 * a2 =60 byte type
		
		byte b1 = 25;
		byte b2 = -20;
		int x = b1 * b2;
		System.out.println("x =" + x);           //x =-500 int type
		System.out.println("mult = " + b1*b2);   //mult = -500 int type 
		
		byte x1 =(byte)(b1*b2);
		System.out.println("x1 =" + x1);      //byte 12
		
		byte c = (byte) x;
		System.out.println("x =" + c);       //byte 12
		
		byte d = (byte) (b1/b2);
		System.out.println("d= "+ d);         //byte -1
		
		float e = d;
		System.out.println("e ="+ e);         //float

}
}
