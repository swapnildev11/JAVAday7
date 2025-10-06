package Oct6;

//Task 9: Flipkart – Product Discount Calculator
//🧩 Scenario:
//
//Flipkart wants a feature to calculate the final price of multiple products after applying discounts.
//Each product has:
//
//A price, and
//
//A discount percentage (e.g., 10% means 10% off on that product).
//
//The system should:
//
//Calculate the discounted price for each product.
//
//Calculate the total payable amount for all products combined.
//
//Show the total discount saved by the customer.
//
//Method Signatures:
//public static double calculateDiscountedPrice(double price, double discountPercent)
//public static double calculateTotalPayable(double[] prices, double[] discounts)
//public static double calculateTotalSavings(double[] prices, double[] discounts)
//
//🧮 Sample Input:
//double[] prices = {1000.0, 800.0, 500.0};
//double[] discounts = {10.0, 20.0, 5.0};
//
//📤 Expected Output:
//Product 1 Final Price: ₹900.0
//Product 2 Final Price: ₹640.0
//Product 3 Final Price: ₹475.0
//--------------------------------
//Total Payable Amount: ₹2015.0
//Total Savings: ₹285.0

//Discounted price = price - (price * discountPercent / 100)
//Total payable = sum of all discounted prices
//Total savings = sum of all discounts applied

public class FlipkartApplication {

	public static double calculateDiscountedPrice(double price, double discountPercent) {
		return price - (price * discountPercent / 100);
	}

	public static double calculateTotalPayable(double[] prices, double[] discounts) {
		double totalAmount = 0;
		for (int i = 0; i < prices.length; i++) {
			totalAmount += prices[i] - (prices[i] * discounts[i] / 100);
		}
		return totalAmount;
	}

	public static double calculateTotalSavings(double[] prices, double[] discounts) {
		double totalSavings = 0;
		for (int i = 0; i < prices.length; i++) {
			totalSavings += prices[i] * discounts[i] / 100;
		}
		return totalSavings;
	}

	public static void main(String[] args) {
		double[] prices = { 1000.0, 800.0, 500.0 };
		double[] discounts = { 10.0, 20.0, 5.0 };
		int count = 1;
		for (int i = 0; i < prices.length; i++) {
			double calculatediscount = calculateDiscountedPrice(prices[i], discounts[i]);
			System.out.println("Product " + count + " Final Price: ₹" + calculatediscount);
			count++;
		}
		System.out.println("--------------------------------");
		double totalPaybleAmount = calculateTotalPayable(prices, discounts);
		double totalSavings = calculateTotalSavings(prices, discounts);
		System.out.println("Total Payable Amount: ₹" + totalPaybleAmount);
		System.out.println("Total Savings: ₹" + totalSavings);
	}

}
