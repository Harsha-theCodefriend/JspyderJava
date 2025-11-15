//fib num at a particular index (includes 0) using recursion 
import java.util.*;
class P65 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter index:");
		int n=new Scanner(System.in).nextInt();
		System.out.println(fib(n));
	}
	static int fib(int n){
		if (n==0||n==1)
		{
			return 1;
		}
		return fib(n-1)+fib(n-2);
	}
}
