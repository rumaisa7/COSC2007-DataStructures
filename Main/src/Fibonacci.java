import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner (System.in);
		System.out.print("Enter the number of terms for Fibonacci sequence: ");
		int n = scanner.nextInt();
		
		int firstTerm = 0, secondTerm = 1;
		System.out.println("Fibonacci sequence");
		for (int i = 1; i<n; i++) {
		System.out.println(firstTerm + "");
		
		
		int nextTerm = firstTerm + secondTerm;
		firstTerm = secondTerm;
		secondTerm = nextTerm;
		
		scanner .close();
		}
	}

}

// class define 
// main method as the entry point 
// taking user input
// initializing first two terms 
// fist fibonacci number 0 and second fibonacci number 1
// printing fibonacci sequence
// loop to genarate fibonacci numbers
// prints the current fibonacci number 
// calculating next fibonacci term
// closing the scanner 
// nextTerm = firstTerm + secondTerm* Formula
