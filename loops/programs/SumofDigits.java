import java.util.Scanner;
class SumofDigits
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scr.nextInt();
		int sum=0,temp=n;
		while (n>0)
		{
			int d=n%10;
			sum+=d;
			n/=10;
		}
		System.out.println("Sum of digits of "+temp+" is "+sum);
		
	}
}
