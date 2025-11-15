import java.util.Scanner;
class PerfectNumRange
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter starting range:");
		int a=scr.nextInt();
		System.out.println("Enter ending range:");
		int b=scr.nextInt();
		for (int i=a;i<=b ;i++ )
		{
			int sum=0;
			for (int j=1;j<=i/2 ;j++ )
			{
				if (i%j==0)
				{
					sum+=j;
				}
			}
			if (sum==i)
			{
				System.out.print(i+" ");
			}
		}
		
	}
}
