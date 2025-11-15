import java.util.Scanner;
class P44 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=n;i>=1;i-- )
		{
			for (int j=1;j<i;j++ )
			{
				System.out.print(" "+" ");
			}
			for (int j=i;j<=n ;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}


/*Another approach

		for (int i=n;i>=1 ;i-- )
		{
			for (int j=1;j<=n ;j++ )
			{
				if (j>=i)
				{
					System.out.print(j+"\t");
				}
				else
				{
					System.out.print("\t");
				}
				
				
			}
			System.out.println();
			
		}
*/