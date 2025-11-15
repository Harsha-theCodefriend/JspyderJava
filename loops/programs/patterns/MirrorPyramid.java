import java.util.Scanner;
class MirrorPyramid 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter height:");
		int height=new Scanner(System.in).nextInt();
		int stars=1;
		int spaces=height-1;
		int midGap=2*(height-1);
		//for rows
		for (int i=1;i<=height ;i++ )
		{
			//leading spaces
			for (int j=1;j<=spaces ;j++ ) 
			{
				System.out.print(" ");
			}
			//first pyramid
			for (int j=1;j<=stars ;j++ )
			{
				System.out.print("*");
				if (j!=stars)
				{
					System.out.print(" ");
				}
			}
			//for mid gap
			for (int j=1;j<=midGap ;j++ )
			{
				System.out.print(" ");
			}
			//second pyramid
			for (int j=1;j<=stars ;j++ )
			{
				System.out.print("*");
				if (j!=stars)
				{
					System.out.print(" ");
				}
			}
			stars+=1;
			spaces--;
			midGap-=2;
			System.out.println();
			
			
			
		}

	}
}
