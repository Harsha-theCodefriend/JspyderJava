import java.util.Scanner;
class  StrongN
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scr.nextInt();
		int sum=0,temp=n;
		while(n>0)
		{
			int d=n%10;
			int prod=1;
			for(int i=1;i<=d;i++)
			{
				prod*=i;
			}
			sum+=prod;
			n/=10;
		}
		System.out.println("Sum = "+sum);
		if(sum==temp) System.out.println("Number is strong number");
		else System.out.println("Number is not Strong number");
	}
}
