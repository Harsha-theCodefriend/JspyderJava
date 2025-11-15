import java.util.Scanner;
class P40 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=n;i>=1 ;i-- )
		{
			for (int j=i;j<=n ;j++ )
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
