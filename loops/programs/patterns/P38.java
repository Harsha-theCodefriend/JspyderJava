import java.util.Scanner;
class P38 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size:");
		int n=new Scanner(System.in).nextInt();
		for (int i=1;i<=n ;i++ )
		{
			for (int j=i;j>=1 ;j-- )
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
