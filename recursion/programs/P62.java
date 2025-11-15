//Factorial using recursion
import java.util.*;
class P62 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a number :");
		int n=new Scanner(System.in).nextInt();
		System.out.println(fact(n));
	}
	static int fact(int n){
		if (n==1)
		{
			return 1;
		}
		return n*fact(n-1);
	}
}
