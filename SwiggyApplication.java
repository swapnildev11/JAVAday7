package Oct6;

//Task 8: Swiggy – Daily Sales Tracker System
//Scenario:
//
//Swiggy wants to track a restaurant’s sales for the day. Each order has an amount, and the system should:
//
//Calculate the total sales.
//
//Find the highest order value.
//
//Find the lowest order value.
//
//Calculate the average order value.
//
//Method Signatures:
//public static double calculateTotalSales(double[] orders)
//public static double findHighestOrder(double[] orders)
//public static double findLowestOrder(double[] orders)
//public static double calculateAverageOrder(double[] orders)
//
//Sample Input:
//double[] orders = {250.0, 180.0, 320.0, 150.0, 400.0};
//
//Expected Output:
//Total Sales: ₹1300.0
//Highest Order: ₹400.0
//Lowest Order: ₹150.0
//Average Order Value: ₹260.0

public class SwiggyApplication {

	public static double calculateTotalSales(double[] orders) {
		double total = 0;
		for (int i = 0; i < orders.length; i++) {
			total += orders[i];
		}
		return total;
	}

	public static double findHighestOrder(double[] orders) {
		double hightest = orders[0];
		for (int i = 0; i < orders.length; i++) {
			if (orders[i] > hightest) {
				hightest = orders[i];
			}
		}
		return hightest;
	}

	public static double findLowestOrder(double[] orders) {
		double lowest = orders[0];
		for (int i = 0; i < orders.length; i++) {
			if (orders[i] < lowest) {
				lowest = orders[i];
			}
		}
		return lowest;
	}

	public static double calculateAverageOrder(double[] orders) {

		double total = 0;
		for (int i = 0; i < orders.length; i++) {
			total += orders[i];
		}
		return total / orders.length;
	}

	public static void main(String[] args) {
		double[] orders = { 250.0, 180.0, 320.0, 150.0, 400.0 };
		double totalSales = calculateTotalSales(orders);
		double highest = findHighestOrder(orders);
		double lowest = findLowestOrder(orders);
		double average = calculateAverageOrder(orders);
		
		System.out.println("Total Sales: ₹" + totalSales);
		System.out.println("Highest Order: ₹" + highest);
		System.out.println("Lowest Order: ₹" + lowest);
		System.out.println("Average Order Value: ₹" + average);
	}

}
