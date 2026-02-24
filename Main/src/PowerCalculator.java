
public class PowerCalculator {


  public static int power (int number, int power) {
	if (power == 0) {
		return 1;
	}
		return number * power(number, power -1); 
	}

	public static void main(String[] args) {

	int number = 2;
	int power = 3;
	
	int result = power (number, power);
	System.out.println(number + " raised to the power of " + power + " is: " + result);
	
	}

}

// since power = 0, the method returns 2* power (2,1)
// since power = 0, the method returns 2* power (2,0)
// power ==0, the method returns 1
// power is 0, base case // if (power ==0) { return 1;
// define numbers , int number =2, int power = 3;
// calling the power method 
// output 