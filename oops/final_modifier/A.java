class A 
{
	public static void main(String[] args) 
	{
		final int i=10;
		System.out.println(i); //10
		//i=20; ---- compile time error(cannot assign a value to final variable i)
		//i++;  ---- compile time error(cannot assign a value to final variable i)
		//i+=4;
		int j=i+4;
		System.out.println(j); // 14
	}
}
