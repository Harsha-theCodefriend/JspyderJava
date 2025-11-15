//num is perfect number when the sum of divisors of the number excluding itself is equal to original

import java.util.Scanner;
class PerfectN
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scr.nextInt();
		int sum=0;
		for(int i=1;i<=(n/2);i++)
		{
			if (n%i==0)
			{
				sum+=i;
			}
			
		}
		if (sum==n) 
		{
			System.out.println("Number is perfect number");
		}
		else
		{
			System.out.println("Number is not perfect number");
		}
		
	}
}
