
public class PrimeCheck {
    public static boolean isPrime(int n, int divisor) {

    	if (n<2) {
    		return false;
    	}
    	
    	if (divisor == 1) {
    		return true;
    	}
    	
    	if (n % divisor == 0) {
    		return false;
    	}
    	
    	return isPrime(n, divisor-1);
    }
    	public static boolean isPrime(int n) {
    		return isPrime(n, n-1);
    	}

        public static void main(String[] args) {
        
        int num1 = 7;
        int num2 = 9;
        
        System.out.println("Is " + num1 + " prime? " + isPrime(num1));
        
        
        System.out.println("Is " + num2 + " prime? " + isPrime(num2));
        }
}
    	  	
   // define class PrimeCheck
   // two parameters ( n ; the number to check, divisor, (starts from n-1)
   // if n is less than 2, return false (prime number are greater than or = to 2)
   // if divisor reaches 1, means n is not divisible by any number between n-1 and 2, so it returns 2 and the number is prime
   // n is not divisible by divisor so n is not prime, return false
   // helper method that calls the recursive function , setting divisor to n-1
   // main method 
   // example values ; printing the results 
   // it prints the output ; for (7) its true; and for (9) its false 
    	
    	