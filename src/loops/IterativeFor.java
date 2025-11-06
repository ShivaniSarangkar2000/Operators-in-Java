package loops;

public class IterativeFor {
	
  void paybill(int age1 , int age2) {
	  if(age1> age2) {
		  System.out.println("person with age " + age1 + " will pay the bill");
	  }
	  else {
		  System.out.println("person with age " + age2 + " will pay the bill");
	  }
  }

  int findMax(int n1,int n2,int n3) {
	  if(n1 > n2 && n1 > n3) {
		  return n1;
		 }
	  else if(n2 > n1 && n2 > n3) {
		  return n2;
	  }
	  else {
		 return n3; 
	  }
  }
  
  
			  
	  
  }




