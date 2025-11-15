import java.util.Scanner;
class P52 //Pyramid program
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		int stars=1;
		int spaces=n-1;
		for (int i=1;i<=n ;i++ )
		{
			for (int j=1;j<=spaces ;j++ )
			{
				System.out.print(" ");
			}
			for (int j=1;j<=stars ;j++)
			{
				System.out.print("*");
			}
			System.out.println();
			stars+=2;
			spaces--;
		}
	}
}
