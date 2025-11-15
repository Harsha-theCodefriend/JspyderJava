import java.util.Scanner;
class ArmstrongNumRange 
{
	public static void main(String[] args) 
	{
		Scanner scr = new Scanner(System.in);
		System.out.println("Enter starting number range:");
		int a = scr.nextInt();
		System.out.println("Enter ending number range:");
		int b = scr.nextInt();
		for (int i=a;i<=b ;i++ )
		{
			int n=i,c=0;
			//number of digits findation
			while (n>0)
			{
				c++;
				n/=10;
			}
			int temp=i,sum=0;
			while (temp>0)
			{
				int d=temp%10,prod=1;
				//calculating digit power number of digits
				for (int j=1;j<=c ;j++ )
				{
					prod*=d;
				}
				sum+=prod;
				temp/=10;
			}
			if (sum==i)
			{
				System.out.print(i+" ");
			}
		}
		
	}
}
