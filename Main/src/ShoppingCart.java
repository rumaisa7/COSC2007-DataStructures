import java.util.Scanner;

public class ShoppingCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner scanner = new Scanner (System.in);
		
		
		String item ;
		double price;
		int quantity;
		char currency;
		double total;
		
		System.out.print("What item would you to buy?: ");
		item = scanner.nextLine();
		
		System.out.print("What is the price for each?: ");
		price = scanner.nextDouble();

		scanner.close();
		
		
		
		
	}

}
