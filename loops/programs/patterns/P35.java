import java.util.Scanner ;
class P35
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=1;i<=n ;i++ )
		{
			char c='A';
			for (int j=1;j<=i ;j++ )
			{
				System.out.print(c);
				c++;
			}
			
			System.out.println();
		}
	}
}
