//sum of digits using recursion
import java.util.*;
class  P63
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number:");
		int n=new Scanner(System.in).nextInt();
		System.out.println(sum(n));
	}
	static int sum(int n){
		if (n<=9)
		{
			return n;
		}
		int d=n%10;
		return d+sum(n/10);
	}
}
