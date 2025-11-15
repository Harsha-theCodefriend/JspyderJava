//sum of natural numbers using recursion
import java.util.*;
class P61 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number:");
		int n=new Scanner(System.in).nextInt();
		System.out.println(sum(n));
	}
	static int  sum(int n){
		if (n==1)
		{
			return 1;
		}
		return n+sum(n-1);
	}
}
