
public class NestedLoopsExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 2;
		for (int i = 1; i<=n; i++) {
		for (int j = 1; j<=n; j ++) {
		for (int k = 1; k<=n; k ++) {

			System.out.println("i: " + i + ", j:" + j + ", k: " + k );
		
		
	}
		}
	}
}
}


// define class 
// main method
// define the variable n* n=2 means all loops will run twice as n detarmines the number of iterations for each loop
// outer loop  i* since n=2, i will take values 1,2
// middle loop j*  since n=2, j will take values 1,2
// inner loop  k*  since n=2, k will take values 1,2
// Print Statement 