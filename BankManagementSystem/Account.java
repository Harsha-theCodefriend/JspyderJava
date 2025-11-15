//Account is abstarct class because it contains the shared properties

abstract class  Account
{
	private int accountNumber;
	private String holderName;
	private double balance;
	
	//constructor
	public Account(int accountNumber,String holderName,double balance){
		this.accountNumber=accountNumber;
		this.holderName=holderName;
		this.balance=balance;
	}
	
	//getter & setters
	public int getAccountNumber(){
		return accountNumber;
	}
	
	public String getHolderName(){
		return holderName;
	}
	
	public double getBalance(){
		return balance;
	}
	
	protected void setBalance(double balance){
		this.balance=balance;
	}
	
	//deposit 
	public void deposit(double amount){
		balance+=amount;
		System.out.println("Deposited $"+amount);
	}
	
	//withdraw -abstract method
	public abstract void withdraw(double amount);
	
	//displayInformation
	public void displayInfo(){
		System.out.println("\nAccount number: "+accountNumber);
		System.out.println("Holder Name: "+holderName);
		System.out.println("Balance: $"+balance);
	}
	
	
}
