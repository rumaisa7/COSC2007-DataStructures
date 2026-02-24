import java.util.Scanner;

		public class ReverseString {
		    public static void main(String[] args) {
		        Scanner scanner = new Scanner(System.in);

		        System.out.print("Enter a string: ");
		        String input = scanner.nextLine();

		        String reversedString = reverse(input);

		        System.out.println("Reversed String: " + reversedString);
		    }

		    public static String reverse(String str) {
		        String reversed = "";
		        
		        for (int i = str.length() - 1; i >= 0; i--) {
		            reversed += str.charAt(i);
		        }
		        
		        return reversed ;
		        
		    }
		}

		
		
	
		
		
	