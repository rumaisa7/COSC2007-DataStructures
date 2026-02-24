
public class NestedLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i =0; i<5; i++) {
		for (int j =0; j<5; j++) {
			System.out.print(i+ ""+j);
		}
		
		System.out.println();

		}
	}

}


// define class
// main method 
// outer loop i* Runs from i=0; i=4;
// inner loop j*  Runs from j=0; j=4;
// print pair i and j 
// + "" ensures i and j are treated as strings
// Moves to a new line after completing the inner loop
// Ensures each row starts on a new line
// total number of iterations = 5*5=25