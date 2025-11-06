package Homework;

public class CheckPrime {
	int n;
	int count = 0;
  String counter(int count) {
	if (count > 0) {
		System.out.println(n + "is not prime");
	} else {
		System.out.println(n + "is prime");
	}
	return null;
  }
	
	//Method 1 - Normal method
	int primeM1(int n) {
		int count = 0;
		for(int i=2; i<n; i++) {
			if(n%i==0) {
				count++;
			}
		}
		return count;
		
	}
	//Method 2 - Normal with break
	int primeM2(int n) {
		int count = 0;
		for(int i=2; i<n; i++) {
			if(n%i==0) {
				count++;
				break;
			}
		}
		return count;
	}
	//Method 3 - n/2 without break
	int primeM3(int n) {
		int count = 0;
		for(int i=2; i<n/2; i++) {
			if(n%i==0) {
				count++;
				
			}
		}
		return count;
	}
	//Method 4 - n/2 with break
		int primeM4(int n) {
			int count = 0;
			for(int i=2; i<n/2; i++) {
				if(n%i==0) {
					count++;
					break;
				}
			}
			return count;
		}
	
		//Method 5 - Square root
				int primeM5(int n) {
					int count = 0;
					for(int i=2; i<Math.sqrt(n); i++) {
						if(n%i==0) {
							count++;
						}
					}
					return count;
				}
	
				//Method 6 -Square root with break
				int primeM6(int n) {
					int count = 0;
					for(int i=2; i<Math.sqrt(n); i++) {
						if(n%i==0) {
							count++;
							break;
						}
					}
					return count;
				}
	
	
	
}
