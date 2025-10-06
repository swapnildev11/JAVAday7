package Oct6;

//write a program to represent simple banking system with a following 
//  1. customer has:
//    -name
//    -Address(another class)
//  2. A BankAccount has:
//	  -Account Number
//	  -balance
//	  -A reference to the Customer who owns it 
//  3. you should be able to:
//	  -create a Customer-
//	  -Link the Customer to an account
//	  -display all details

   // this is example aggregation(has a relation)
class Customer {
	private String name;
	Address address;

	Customer(String name, Address address) {
		this.name = name;
		this.address = address;
	}

	public String getName() {
		return name;
	}
}

class Address {
	private String streetName;
	private String cityName;
	private String state;
	private String country;
	private int pinCode;

	Address(String streetName, String cityName, String state, String country, int pinCode) {
		this.streetName = streetName;
		this.cityName = cityName;
		this.country = country;
		this.pinCode = pinCode;
		this.state = state;
	}

	public String getAddressDetails() {
		return "Street Name: " + streetName + "\nCity Name: " + cityName + "\nCountry Name: " + country + "\nPin Code: "
				+ pinCode + "\nState : " + state;
	}
}

class BankAccount {
	private long accountNumber;
	private double balance;
	Customer customer;

	BankAccount(long accountNumber, double balance, Customer customer) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.customer = customer;
	}

	public String  displayAllBankDetails() {
		return "Accout Number: " + accountNumber+
		"\nBalance :" + balance+
		"\nCustomer Name :" + customer.getName()+
		"\nAddress Details : \n" +customer.address.getAddressDetails();
	}
}

public class MainUser {
	public static void main(String args[]) {
		Address a1 = new Address("Nit", "Ameerpet", "Hydrabad", "India", 435434);
		Customer c1 = new Customer("James", a1);
		BankAccount b1 = new BankAccount(483774837, 50000, c1);
		System.out.println("Details of the Bank Account : \n"+b1.displayAllBankDetails());
	}
}
