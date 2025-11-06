package Homework;

public class Prime {
	// method 1 - Normal method
	public String isPrime1(int number) {
		long starttime = System.currentTimeMillis();
		int count = 0;
		if (number <= 1) {
			System.out.println(number + "is not prime");
		}
		for (int i = 2; i < number; i++) {

			if (number % i == 0) {
				count++;
			}
		}

		if (count > 0) {
			System.out.println(number + "is not prime");
		} else {
			System.out.println(number + "is prime");
		}

		long endtime = System.currentTimeMillis();

		System.out.println("Execution time :" + (endtime - starttime));
		return null;
	}

	// method 2 - Normal method with break
	public String isPrime2(int number) {
		long starttime = System.currentTimeMillis();
		int count = 0;
		if (number <= 1) {
			System.out.println(number + "is not prime");
		}
		for (int i = 2; i < number; i++) {

			if (number % i == 0) {
				count++;
				break;
			}
		}

		if (count > 0) {
			System.out.println(number + "is not prime");
		} else {
			System.out.println(number + "is prime");
		}

		long endtime = System.currentTimeMillis();

		System.out.println("Execution time :" + (endtime - starttime));
		return null;
	}

	// method 3- (number/2) without break
	public String isPrime3(int number) {
		long starttime = System.currentTimeMillis();
		int count = 0;

		for (int i = 2; i < (number / 2); i++) {
			if (number <= 1) {
				System.out.println(number + "is not prime");
			} else {
				if (number % i == 0) {
					count++;
				}
			}
		}

		if (count > 0) {
			System.out.println(number + "is not prime");
		} else {
			System.out.println(number + "is prime");
		}
		long endtime = System.currentTimeMillis();

		System.out.println("Execution time :" + (endtime - starttime));
		return null;
	}

	// method 4 - (number/2) with break
	public String isPrime4(int number) {
		long starttime = System.currentTimeMillis();
		int count = 0;

		for (int i = 2; i < (number / 2); i++) {
			if (number <= 1) {
				System.out.println(number + "is not prime");
			} else {
				if (number % i == 0) {
					count++;
					break;
				}
			}
		}

		if (count > 0) {
			System.out.println(number + "is not prime");
		} else {
			System.out.println(number + "is prime");
		}
		long endtime = System.currentTimeMillis();

		System.out.println("Execution time :" + (endtime - starttime));
		return null;
	}

	// method 5 - Square root without break
	public String isPrime5(int number) {
		long starttime = System.currentTimeMillis();
		int count = 0;

		for(int i=2; i<Math.sqrt(number); i++) {
			if (number <= 1) {
				System.out.println(number + "is not prime");
			} else {
				if (number % i == 0) {
					count++;
				
				}
			}
		}

		if (count > 0) {
			System.out.println(number + "is not prime");
		} else {
			System.out.println(number + "is prime");
		}
		long endtime = System.currentTimeMillis();

		System.out.println("Execution time :" + (endtime - starttime));
		return null;
}
	// method 5 - Square root with break
		public String isPrime6(int number) {
			long starttime = System.currentTimeMillis();
			int count = 0;

			for(int i=2; i<Math.sqrt(number); i++) {
				if (number <= 1) {
					System.out.println(number + "is not prime");
				} else {
					if (number % i == 0) {
						count++;
						break;
					}
				}
			}

			if (count > 0) {
				System.out.println(number + "is not prime");
			} else {
				System.out.println(number + "is prime");
			}
			long endtime = System.currentTimeMillis();

			System.out.println("Execution time :" + (endtime - starttime));
			return null;
		}

}