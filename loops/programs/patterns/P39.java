import java.util.Scanner; 
class P39
{
	public static void main(String[] args) 
	{
		System.out.println("Enter size:");
		int n=new Scanner (System.in).nextInt();
		for (int i=n;i>=1;i-- )
		{
			for (int j=n;j>=i ;j-- )
			{
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
