
public class PowerNumber {
	
    public static int power(int number, int power) {
    	
        if (power == 0) {
            return 1; 
        }
        return number * power(number, power - 1);
    }

    public static void main(String[] args) {
        System.out.println(power(2, 3)); // Output: 8
    }
}

