//driver class
class BankDemo 
{
	public static void main(String[] args) 
	{
		Account acc1=new SavingsAccount(1001,"Harsha",5000,5.0);
		Account acc2=new CurrentAccount(1002,"Saketh",15000,5000);
		
		acc1.displayInfo();
		acc1.deposit(7000);
		acc1.withdraw(2000);
		((SavingsAccount) acc1).applyInterest();
		acc1.displayInfo();
		
		System.out.println("-----------------");
		
		acc2.displayInfo();
		acc2.deposit(7000);
		acc2.withdraw(27000);
		//acc2.deposit(15000);
		acc2.displayInfo();
		
		
		
		
	}
}
