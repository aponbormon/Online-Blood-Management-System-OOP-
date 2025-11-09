
import java.lang.*;

public class Account {
	private String name;
	private String accNo;

	// NEED TO BE SAVED AS DOUBLE, SO NEED TO MAKE NECESSARY CHANGES IN DASHBOARD
	private String balance;
	private String address;

	public Account(String name, String accNo, String balance, String address) {
		this.name = name;
		this.accNo = accNo;
		this.balance = balance;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public String getAccNo() {
		return accNo;
	}

	public String getbalance() {
		return balance;
	}

	public String getaddress() {
		return address;
	}

	public void display() {
		System.out.println("Name: " + name);
		System.out.println("ACC NO: " + accNo);
		System.out.println("Balancee: " + balance);
		System.out.println("Address: " + address);
	}
}