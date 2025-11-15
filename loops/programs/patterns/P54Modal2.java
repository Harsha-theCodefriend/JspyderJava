import java.util.Scanner;
class P54Modal2
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		int spaces=n-1;
		for (int i=n;i>=1 ;i-- )
		{
			for (int j=1;j<=spaces ;j++ )
			{
				System.out.print(" ");
			}
			for (int j=n;j>=i ;j-- )
			{
				System.out.print(j);
			}
			for (int j=i+1;j<=n ;j++ )
			{
				System.out.print(j);
			}
			spaces--;
			System.out.println();
		}
	}
}
