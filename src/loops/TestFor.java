package loops;

public class TestFor {

	public static void main(String[] args) {
//		int jay = 24;
//		int viru = 23;
//		
//		
//		IterativeFor obj1 = new IterativeFor();
//		
//		obj1.paybill(jay, viru);
//		
//		int n1 = 23;
//		int n2 = 21;
//		int n3 = 24;
//		int max = obj1.findMax(n1,n2,n3);  //System.out.println(obj1.findMax(n1,n2,n3));
//		System.out.println(max);
		int x = 10;
		int y = 20;
		int z;
		z = x;
		x = y;
		y = z;
		System.out.println("x= "+ x);
		System.out.println("y= "+ y);
		
		int p = 10;
		int q = 20;
		p = p + q;
		q = p - q;
		p = p - q;
		System.out.println("p= "+ p);
		System.out.println("q= "+ q);
		
		//swapping using bitwise operator xor
		int i = 10;
		int j = 20;
		i = i ^ j;
		j = i ^ j;
		i = i ^ j;
		System.out.println("i= "+ i);
		System.out.println("j= "+ j);
		
		
		}

}
