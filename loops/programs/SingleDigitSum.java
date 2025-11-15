//sum the digits of number until to get the sum in single digits

import java.util.Scanner;
class SingleDigitSum 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scr.nextInt();
		int sum=0,temp=n;
		while (n>0)
		{
			sum+=(n%10);
			n/=10;
			if (n==0 && sum>9)
			{
				System.out.println(sum);
				n=sum;
				sum=0;
			}
		}
		System.out.println("Single digit sum = "+sum);
	}
}

//Another apporach
class ParallelSum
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
			if (sum>9)
			{
				System.out.println(sum);
				int dd=sum%10;
				int nn=sum/10;
				sum=dd+nn;
			}
		}
		System.out.println("Sum="+sum);
	}
}
