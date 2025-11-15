import java.util.Scanner;
class Factorial 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scr.nextInt();
		
		int prod=1;
		for (int i=1;i<=n ;i++ )
		{
			prod*=i;
		}
		System.out.println("Factorial of a number "+n+" = "+prod);
	}
}
