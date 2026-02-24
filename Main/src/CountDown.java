

public class CountDown {

    public static void countDown(int number) {

    	if (number < 0) {
            return;
        }
        
        System.out.print(number + " ");
        
        countDown(number - 1);
    }
    
    public static void main(String[] args) {
        countDown(3);
    }
}

// CountDown class contains the method countDown
// if (number<0) checks if the number is less than 0
// method calls itself number-1, reducung the value of number by 1 on each recursive call
// main method calls countDown(3), it will start from 3
// program prints the numbers from 3 down to 0 
// method checks if the number is less than 0 and since its -1, the method returns--