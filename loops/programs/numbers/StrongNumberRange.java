import java.util.Scanner;
class StrongNumberRange 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter starting number:");
		int a=scr.nextInt();
		System.out.println("Enter ending number:");
		int b=scr.nextInt();
		for (int i=a;i<=b ;i++ )
		{
			int n=i,sum=0;
			while (n>0)
			{
				int d=n%10,prod=1;
				for (int j=1;j<=d ;j++ )
				{
					prod*=j;
				}
				sum+=prod;
				n/=10;
			}
			if (sum==i)
			{
				System.out.print(i+" ");
			}
		}
	}
}
