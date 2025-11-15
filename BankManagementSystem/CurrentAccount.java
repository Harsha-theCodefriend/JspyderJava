class CurrentAccount extends Account 
{
	private double overdraftLimit;
	
	//constructor
	public CurrentAccount(int accountNumber,String holderName,double balance,double overdraftLimit)
	{
		super(accountNumber,holderName,balance);
		this.overdraftLimit=overdraftLimit;
		
	}
	
	
	
	@Override
	public void withdraw(double amount){
		if (getBalance()+overdraftLimit >= amount)
		{
			setBalance(getBalance()-amount);
			System.out.println("Withdraw $"+amount);
		}
		else{
			System.out.println("Overdraft Limit exceeded!");
		}
	}
}
