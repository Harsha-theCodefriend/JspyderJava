import java.util.Scanner;
class P48 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size:");
		int n=new Scanner(System.in).nextInt();
		
		for (int i=1;i<=n;i++ )
		{
			for (int j=1;j<i ;j++ )
			{
				System.out.print(" ");
			}
			for (int j=i;j<=n ;j++ )
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}


/*approach2
		for (int i=n;i>=1;i-- )
		{
			for (int j=n-i;j>=1 ;j-- )
			{
				System.out.print("\t");
			}
			for (int j=n-(i-1);j<=n ;j++ )
			{
				System.out.print(j+"\t");
			}
			System.out.println();
		}
		*/
		
		
/*approach3
		for (int i=n;i>=1;i-- )
		{
			for (int j=1;j<=n ;j++ )
			{
				if (i+j>n)
				{
					System.out.print(j);
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
		
*/