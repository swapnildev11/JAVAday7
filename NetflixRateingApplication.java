package Oct6;

//Task 4: Netflix – Rating System for a Show
//Real-World Scenario:
//After watching a show, Netflix users leave star ratings (1 to 5). The platform wants to:
//Calculate the average rating.
//Count how many 5-star ratings a show has received.
//
//Task Description:
//Write methods that analyze an array of integer ratings.
//
//Method Signatures:
//public static double averageRating(int[] ratings)
//public static int countFiveStars(int[] ratings)
//
//Sample Input:
//int[] ratings = {5, 4, 3, 5, 2, 1, 5, 4};
//
//Expected Output:
//Average Rating: 3.625
//5-Star Ratings: 3
import java.util.Scanner;

public class NetflixRateingApplication {
	public static double averageRating(int[] ratings) {
		double total= 0;
		double average= 0;
		for(int i=0;i<ratings.length;i++) {
			total+=ratings[i];
		}
		average=total/ratings.length;
		return average;
	}
	public static int countFiveStars(int[] ratings) {
		int count=0;
		for(int i=0;i<ratings.length;i++) {
			if(ratings[i]==5) {
				count++;
			}
		}
		return count;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number of Users : ");
		int noCust = sc.nextInt();
		System.out.println("Enter rating of each users : ");
		int arr[] = new int[noCust];

		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		double average=averageRating(arr);
		int count=countFiveStars(arr);
		System.out.println("Average Rating: "+average);
		System.out.println("5-Star Ratings: "+count);
	}
}
