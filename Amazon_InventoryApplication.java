package Oct6;

//Task 5: Amazon – Inventory System
//Amazon’s backend maintains inventory stock for all listed items. The system should:
//Check if any item is out of stock.
//Calculate the total number of items available in stock.
//
//Task Description:
//You are given an array of item quantities in a warehouse.
//
//Method Signatures:
//public static boolean isAnyOutOfStock(int[] quantities)
//public static int calculateTotalStock(int[] quantities)
//
//Sample Input:
//int[] quantities = {10, 4, 0, 15, 6};
//
//Expected Output:
//Any Item Out of Stock: Yes
//Total Available Stock: 35

public class Amazon_InventoryApplication {
	
	public static boolean isAnyOutOfStock(int[] arr) {
		boolean stock=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				stock=true;
			}
			
		}
		return stock;
		}
	public static int calculateTotalStock(int[] arr) {
		int total=0;
		for(int i=0;i<arr.length;i++) {
			total+=arr[i];
		}
		return total;
	}
	
	public static void main(String[] args) {
		int[] quantities = {10, 4, 0, 15, 6};
		
		boolean stock=isAnyOutOfStock(quantities);
		int total=calculateTotalStock(quantities);
		if(stock) {
			System.out.println("Any Item Out of Stock: Yes");
		}
		else {
			System.out.println("Any Item Out of Stock: No");
		}
		
		System.out.println("Total Available Stock: "+total);
	}

}
