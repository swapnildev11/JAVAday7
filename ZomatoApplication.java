package Oct6;

//Task 7: Zomato – Order Summary System
// Scenario:
//Zomato wants to build a backend feature to summarize a customer's food order.
//Each order consists of multiple food items, and each item has a price.

//The system should:
//Calculate the total bill.
//Apply GST (5%) to the total bill.
//Check if the user qualifies for a free delivery (orders above ₹300).

//Method Signatures:
//public static double calculateTotal(double[] prices)
//public static double calculateGST(double total)
//public static boolean isEligibleForFreeDelivery(double total)
// Sample Input:
//double[] prices = {120.0, 80.0, 150.0};
//Expected Output:
//Order Total: ₹350.0
//GST (5%): ₹17.5
//Total Payable: ₹367.5
//Eligible for Free Delivery: Yes
import java.util.Scanner;

public class ZomatoApplication {

	public static double calculateTotal(double[] prices) {
		double totalBill = 0;
		for (int i = 0; i < prices.length; i++) {
			totalBill += prices[i];
		}
		return totalBill;
	}

	public static double calculateGST(double total) {
		double GST = (total * 0.05);
		return GST;
	}

	public static boolean isEligibleForFreeDelivery(double total) {
		boolean check = false;
		if (total > 300) {
			check = true;
		}
		return check;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No of Items =");
		int noOfItem = sc.nextInt();
		System.out.println("Enter Prices of all Items = ");
		double prices[] = new double[noOfItem];
		for (int i = 0; i < prices.length; i++) {
			prices[i] = sc.nextDouble();
		}
		double totalBill = calculateTotal(prices);
		double GST = calculateGST(totalBill);
		boolean check = isEligibleForFreeDelivery(totalBill + GST);

		System.out.println("Order Total: ₹" + totalBill);
		System.out.println("GST (5%): ₹" + GST);
		if (check) {
			System.out.println("Eligible for Free Delivery: Yes");
		} else {
			System.out.println("Eligible for Free Delivery: No");
		}

	}

}
