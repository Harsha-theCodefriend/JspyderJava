import java.util.Scanner;
class P56 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Height:");
		int n=new Scanner(System.in).nextInt();
		int stars=1;
		int spaces=n/2;
		//for rows
		for (int i=1;i<=n ;i++ )
		{
			//for spaces
			for (int j=1;j<=spaces ;j++ )
			{
				System.out.print(" ");
			}
			//for stars pyramid
			for (int j=1;j<=stars ;j++ )
			{
				System.out.print("*");
			}
			if (i<=n/2)
			{
				spaces--;
				stars+=2;
			}
			else
			{
				spaces++;
				stars-=2;
			}
			System.out.println();
		}
	}
}
