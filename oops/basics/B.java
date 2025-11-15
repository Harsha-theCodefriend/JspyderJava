class B 
{
	int i;
	static void m1()
	{
		System.out.println(i); //(compile time error)non-static variable i cannot be referenced from a static context
	}
	void m2()
	{
		System.out.println(i);
	}
	
}

//non static members can be referenced by directly from non-stat methods of current class
//as we create the object to call the m2() non-stat methods in future