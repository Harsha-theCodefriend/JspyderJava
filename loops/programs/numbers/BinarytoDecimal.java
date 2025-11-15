import java.util.Scanner;
class BinarytoDecimal 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter binary number:");
		int n=scr.nextInt();
		int sum=0;
		int c=0;
		while(n>0)
		{
			int d=n%10;
			int prod=1,result=0;
			for(int i=0;i<c;i++)
			{
				prod*=2;
			}
			c++;
			result=d*xprod;
			sum+=result;
			n/=10;
		}
		System.out.println(sum);
	}
}
