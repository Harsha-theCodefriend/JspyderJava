import java.util.Scanner;
class SpyNumber 
{
	
	public static void main(String[] args){
		System.out.println("Enter a number : ");
		int n=new Scanner(System.in).nextInt();
		int sum=0,product=1,temp=n;
		while (n>0)
		{
			int digit=n%10;
			sum+=digit;
			product*=digit;
			n/=10;
		}
		if (sum==product)
		{
			System.out.println(temp+" is a spy number");
		}
		else System.out.println(temp+" is not a spy number");
	
	
	
	
	}
}