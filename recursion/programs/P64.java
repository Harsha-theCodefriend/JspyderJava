//displaying digits
class  P64
{
	public static void main(String[] args) 
	{
		display(46592);
	}
	static void display(int n){
		if (n==0)
		{
			return ;
		}
		System.out.println(n%10);
		 display(n/10);
	}
}
