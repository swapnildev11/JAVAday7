package Oct6;

//Task 6: Paytm – Transaction Summary System

//Scenario:
//Paytm wants to analyze a user’s wallet transactions over a week. 
//Each transaction can be positive (money added) or negative (money spent).
//The system should:
//Calculate the total amount added,
//Calculate the total amount spent,
//Determine the final wallet balance.
//Method Signatures:
//public static double totalAmountAdded(double[] transactions)
//public static double totalAmountSpent(double[] transactions)
//public static double calculateWalletBalance(double[] transactions)
//Sample Input:
//double[] transactions = {500.0, -200.0, -100.0, 1000.0, -300.0};
//Expected Output:
//Total Amount Added: ₹1500.0
//Total Amount Spent: ₹600.0
//Final Wallet Balance: ₹900.0
import java.util.Scanner;
public class PaymentApplication {

	public static double totalAmountAdded(double[] arr) {
		double added = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				added += arr[i];
			}
		}
		return added;
	}

	public static double totalAmountSpent(double[] arr) {
		double spent = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < 0) {
				spent += -arr[i];
			}
		}
		return spent;
	}

	public static double calculateWalletBalance(double[] arr) {
		return totalAmountAdded(arr) - totalAmountSpent(arr);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no Of Transaction :");
		int noOfTransaction=sc.nextInt();
		double transactions[]=new double[noOfTransaction];
	     System.out.println("Enter the All Transaction Amount =");
	     for(int i=0;i<transactions.length;i++) {
	    	 transactions[i]=sc.nextDouble();
	     }
		double added = totalAmountAdded(transactions);
		double spent = totalAmountSpent(transactions);
		double total = calculateWalletBalance(transactions);
		System.out.println("Total Amount Added: ₹" + added);
		System.out.println("Total Amount Spent: ₹" + spent);
		System.out.println("Final Wallet Balance: ₹" + String.format("%.2f", total));
	}

}
