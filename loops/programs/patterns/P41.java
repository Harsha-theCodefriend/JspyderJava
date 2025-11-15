import java.util.Scanner;
class P41 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		//for lines(rows)
		for (int i=1;i<=n ;i++ )
		{
			for (int j=1;j<=(n-i) ;j++ )//for spaces
			{
				System.out.print(" ");
			}
			for (int j=1;j<=i ;j++ ) //for letters(Stars)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}

class P41Approach2
{
	public static void main(String[] args) 
	{
		
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=1;i<=n ;i++ )
		{
			for (int j=1;j<=n ;j++ )
			{
				if (j<=n-i)
				{
					System.out.print(" ") ;
				}
				else
				{
					System.out.print("*");
				}
			}
			System.out.println();
		}
	}
	
}