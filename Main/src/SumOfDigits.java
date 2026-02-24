
public class SumOfDigits {
    public static int sumOfDigits(int number) {

    	if (number == 0) {
            return 0;
        }
        return (number % 10) + sumOfDigits(number / 10);
    }

    public static void main(String[] args) {
        int num = 789;
        
        System.out.println("Sum of digits of " + num + " is: " + sumOfDigits(num));
    }
}

// class named SumOfDigits
// base case : number == 0, return 0
// 789 is passed to SumOfDigits as int number 
// 789 % 10 = 9 , SumOfDigits 78
// 78 % 10 = 8, SumOFDigits 7
// 7 % 10 = 7 , SumOFDigits 0
// SumOfDigits returns 0 as the base case ( number ==0, return 0)
// the sum is 7+8+9 = 24 
// Sum Of Digits of 789 is : 24 
