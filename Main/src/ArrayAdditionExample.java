
public class ArrayAdditionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int [][] a = { {1,2,3}, {4,5,6}};
		int [][] b = { {7,8,9}, {10,11,12} };		
		int [][] c = new int [2][3];
		
		for (int i=0; i<a.length; i++) {
			for (int j =0; j<a.length; j++) {
				c[i][j] = a[i][j] + b[i][j];
			}
		}
		
		for (int i=0; i<c.length; i++) {
			for (int j=0; j<c.length; j++) {
				System.out.println("a[" + i +"][" + j + "] = " + a[i][j] + 
						", b[" + i + "][" + j + "]= " + b[i][j] +
						", c["+ i + "]["+ j + "]= " + c[i][j]);
				
			
			}
		}
			
		}
		
	}

// class define
// main method
// defining 2d arrays a and b (2 rows and 3 coloums)
// A 3rd 2d array c is declared to store the sum
// nested loops*outer loop i* inner loop j* 
// printing the resultof a,b,c using nested loops

