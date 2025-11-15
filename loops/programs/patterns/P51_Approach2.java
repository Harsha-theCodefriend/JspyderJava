import java.util.Scanner;
class P51_Approach2
{
	public static void main(String[] args) 
	{
		System.out.println("Enter Size:");
		int n=new Scanner(System.in).nextInt();
		int c=1;
		for (int i=1;i<=n ;i++ )
		{
			if (i%2!=0)
			{
				for (int j=1;j<=n ;j++ )
				{
					System.out.print(c++ + "\t");
				}
			}
			else
			{
				int d=i*n;
				int temp=c;
				for (int j=d;j>=temp ;j-- )
				{
					System.out.print(j+"\t");
					c++;
					
				}
			}
			System.out.println();
		}
	}
}
