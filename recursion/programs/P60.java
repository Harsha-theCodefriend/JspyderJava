//print numbers in a range using recursion
class P60 
{
	public static void main(String[] args) 
	{
		display(7,17);
	}
	static void display(int start,int end){
		if (start>end)
		{
			return;
		}
		System.out.println(start);
		display(start+1,end);
	}
}
