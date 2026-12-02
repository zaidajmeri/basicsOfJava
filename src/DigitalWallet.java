package Encapsulation;

public class DigitalWallet {
	private String ownerName;
	private double balance;
	private int pin;

	public DigitalWallet(String ownerName, double balance, int pin) {
		this.ownerName = ownerName;
		this.pin = pin;

		setBalance(balance);
	}

	public String getownerName() {
		return ownerName;
	}

	public double getBalance() {
		return balance;
	}

	private void setBalance(double balance) {
		if(balance >= 0) {
			this.balance = balance;
		}
		else {
			this.balance = 0;
			System.out.println("Initial balance cannot be negative, Set to 0");
		}
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Deposited " + amount + "\nNew Balance: " + balance);
		} else {
			System.out.println("Invalid deposit amount");
		}
	}

	public void withdraw(double amount, int enteredPin) {
		if (enteredPin != this.pin) {
			System.out.println("Incorrect PIN Transaction blocked");
			return;
		} else if (amount <= 0 || amount > this.balance) {
			System.out.println("Insufficient balance or invalid amount");
			return;
		} else {
			balance -= amount;
			System.out.println("Withdrawn amount: " + amount + "\nremaining balance: " + balance);
		}
	}

}
