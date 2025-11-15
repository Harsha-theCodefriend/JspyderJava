class A 
{
	public static void main(String[] args) 
	{
		m1(1);
	}
	static void m1(int i){
		System.out.println(i);
		if (i>=3)
		{return;
		}
		m1(i+1);
		System.out.println("----------");
		System.out.println(i);
		m1(i+1);
		System.out.println("__________");
		System.out.println(i);
	}
}
