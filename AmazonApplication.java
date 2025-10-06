package Oct6;

//Task 1: Amazon – Shopping Cart Billing System
//On Amazon, users add multiple items to their shopping cart. Each item has a price.
//Amazon needs to:
//Calculate the total cart value.
//Check if the user is eligible for free shipping (orders over ₹499 qualify).
//Optionally apply a 10% discount for premium users.
//
//Task Description:
//Implement a program where:
//- You accept an array of item prices.
//- You calculate the total bill.
//- You determine free shipping eligibility.
//- You calculate the discounted price if the customer is premium.
//
//Method Signatures:
//public static double calculateCartTotal(double[] prices)
//public static boolean isEligibleForFreeShipping(double total)
//public static double applyDiscount(double total, boolean isPremiumUser)
//
//Sample Input:
//double[] prices = {199.0, 120.0, 190.0}; // total = 509.0
//boolean isPremiumUser = true;
//
//Expected Output:
//Cart Total: ₹509.0
//Eligible for Free Shipping: Yes
//Discounted Total (Premium User): Rs. 458.1
import java.util.Scanner;
import java.util.Arrays;

public class AmazonApplication 
{
	private static double applyDiscount;
	public static double calculateCartTotal(double arr[]) 
	{
		double total=0;
		for (int i = 0; i < arr.length; i++) {
			total += arr[i];
		}
		return total;
	}
	public static boolean isEligibleForFreeShipping(double total)
	{
		if(total>499)
		{
			return true;
		}
		return false;
	}
	public static double applyDiscount(double total, boolean isPremiumUser)
	{
		if(isPremiumUser)
		{
			return total-=(total*0.10);
		}
		return total;	
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of Product :  ");
		int size = sc.nextInt();
		System.out.println("Enter price of Product :");
		double arr[] = new double[size];
		for (int i = 0; i < arr.length; i++) 
		{
		 arr[i] = sc.nextDouble();
		}
		double calculateCartTotal = calculateCartTotal(arr);
		boolean eligibleForFreeShipping = isEligibleForFreeShipping(calculateCartTotal);
		double applyDiscount = applyDiscount(calculateCartTotal, true);
		System.out.println("calculate Cart Total = "+calculateCartTotal);
		System.out.println("eligibleForFreeShipping ="+eligibleForFreeShipping);
		System.out.println("applyDiscount = "+applyDiscount);
		if(eligibleForFreeShipping) {
			applyDiscount=applyDiscount;
		}
		else {
			applyDiscount+=40;
		}
		System.out.println("Total Bill ="+applyDiscount);
	}

}
