package Oct6;

//Task 2: Netflix – Episode Watch Time Analytics
//Netflix wants to analyze how much time a user spends watching episodes of a series.
//Each episode has a watch time (in minutes). You need to:
//Calculate average watch time.
//Identify which episode was watched the most.
//
//Task Description:
//You are given an array where each element represents the minutes watched for each episode.
//
//Method Signatures:
//public static double calculateAverageWatchTime(int[] watchTimes)
//public static int findMostWatchedEpisode(int[] watchTimes) // Return index
//
//Sample Input:
//int[] watchTimes = {45, 50, 55, 60, 48};
//
//Expected Output:
//Average Watch Time: 51.6 minutes
//Most Watched Episode: Episode 4 (60 minutes)
import java.util.Scanner;
public class NetflixApplication {
	
	public static double calculateAverageWatchTime(int arr[]) {
		double total=0;
		for(int i=0;i<arr.length;i++) {
			total+=arr[i];
		}
		double average=total/arr.length;
		return average;	
	}
	
	public static int findMostWatchedEpisode(int arr[]) {
		int maxTime=0;
		int no=0;
		
		for(int i=0;i<arr.length;i++) {
			
		   if(arr[i]>maxTime) {
			   maxTime=arr[i];
			   no=i;
		   }
		}
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]==maxTime) {
//				no+=i;
//			}
//		}
		return no+1;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter No of Episode =");
		int noEpisode=sc.nextInt();
		System.out.println("Enter Time of Episode =");
		int arr[]=new int[noEpisode];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		double result=calculateAverageWatchTime(arr);
		int most=findMostWatchedEpisode(arr);
		System.out.println("Average Watch Time: "+result+" minutes");
		System.out.println("Most Watched Episode: Episode "+most);
		
	}

}
