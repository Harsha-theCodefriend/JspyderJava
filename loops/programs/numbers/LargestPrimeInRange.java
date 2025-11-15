import java.util.Scanner;
class LargestPrimeInRange 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter Starting range:");
		int a=scr.nextInt();
		System.out.println("Enter ending range:");
		int b=scr.nextInt();
		for(int i=b;i>=a;i--)
		{
			if (i<=1 || (i%2==0 && i!=2)) continue; 
			boolean flag=true;
			for(int j=2;j<=i/2;j++)
			{
				if (i%j==0)
				{
					flag=false;
					break;
				}
			}
			
			if (flag)
			{
				System.out.println(i);
				break;
			}
		}
		
	}
}
