//first 10 natural numbers using recursion
class  P59
{
	public static void main(String[] args) 
	{
		natural(1);
	}
	static void natural(int n){
		if (n>10) return;
		System.out.println(n);
		natural(n+1);
	}
}
