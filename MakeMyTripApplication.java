package Oct6;

import java.util.Scanner;

//Task 3: MakeMyTrip – Flight Fare Analyzer
//MakeMyTrip displays various flight options between two cities. It wants to:
//Show users the lowest, highest, and average fare among all available flights.
//
//Task Description:
//You are given an array of flight fares for a specific route. Your task is to analyze
//this data and return key statistics.
//
//Method Signature:
//public static void analyzeFares(double[] fares)
//
//Sample Input:
//double[] fares = {4200.0, 3890.0, 5000.0, 4450.0, 3900.0};
//
//Expected Output:
//Lowest Fare: ₹3890.0
//Highest Fare: ₹5000.0
//Average Fare: ₹4288.0

public class MakeMyTripApplication {
	public static void analyzeFares(int arr[]) {
		int lowest=arr[0];
		int highest=0;
		double total=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<lowest) {
				lowest=arr[i];
			}
			if(arr[i]>highest) {
				highest=arr[i];
			}
			total+=arr[i];
		}
		double average=total/arr.length;
		System.out.println("Lowest Fare: ₹"+lowest);
		System.out.println("Highest Fare: ₹"+highest);
		System.out.println("Average Fare: ₹"+average);
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter No of Fares =");
		int noFares=sc.nextInt();
		System.out.println("Enter price of each fares =");
		int arr[]=new int[noFares];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		analyzeFares(arr);
	}
}
