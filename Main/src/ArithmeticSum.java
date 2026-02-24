
public class ArithmeticSum { 

	public static int sum(int N) {
 
		if (N == 1) { 
			
			return 1;
		}
		
			return sum (N -1) +N;
		}
	
			public static void main (String[] args) {
				
		int N =5;
		
		System.out.println("The sum of the arithmetic series from 1 to " + N + " is: " + sum (N));
			}
		
	}

// firstly we define the class
// recursive method, method called sum, with integer N and returns and integer
// base case; if n =1, the method returns 1, we use base case to stop the recursion
// recursive step; if n is not =1, the method itself is N -1
// we set n =5; the sum will be calculated 1 to 5

