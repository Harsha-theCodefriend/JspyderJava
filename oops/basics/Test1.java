class Test1 
{
	public static void main(String[] args) 
	{
		A.i=20;   //i is static member 
		
		A.m1();        // m1 is static method
		
		A a1=new A();
		A a2=new A();
		
		a1.m2();		//m2 is non-stat method
		a2.m2();
		
	}
}

//static members are can be returned directly from both static and non-static menthods of current class.