public class  SavingsAccount extends Account
{
	private double interestRate;
	
	//constructor
	public SavingsAccount(int accountNumber,String holderName,double balance,double interestRate)
	{
		super(accountNumber,holderName,balance);
		this.interestRate=interestRate;
	}
	
	
	
	//applyInterest
	public void applyInterest(){
		double interest=getBalance() * interestRate/100;
		setBalance(getBalance()+interest);
		System.out.println("Interest applied $"+interest);
	}
	
	@Override
	public void withdraw(double amount){
		if (getBalance() >= amount)
		{
			setBalance(getBalance()-amount);
			System.out.println("Withdraw $"+amount);
		}
		else{
			System.out.println("Insufficient balance!");
		}
	}
	
}
