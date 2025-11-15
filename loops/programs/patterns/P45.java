import java.util.Scanner;
class P45 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=n;i>=1 ;i-- )
		{
			for (int j=1;j<i ;j++ )
			{
				System.out.print("\t");
			}
			for (int j=n;j>=i ;j-- )
			{
				System.out.print(j+"\t");
			}
			System.out.println();
		}
	}
}


/*another approach

		for (int i=n;i>=1 ;i-- )
		{
			int k=n;
			for (int j=1;j<=n ;j++ )
			{
				if (j>=i)
				{
					System.out.print(k-- + "\t");
				}
				else
				{
					System.out.print("\t");
				}
				
			}
			
			System.out.println();
		}

*/