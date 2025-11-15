class A
{
	int i;
	void m1()
	{
		int i=1;
		System.out.println("m1 starts");
		System.out.println(i);
		System.out.println(this.i);
		System.out.println("m1 ends");
	}
}


class Test1

{
	public static void main(String[] args) 
	{
		 
		
		A a1=new A();
		a1.i=10;
		
		A a2=new A();
		a2.i=20;
		
		a1.m1();
		a2.m1();
		
		//A.m1(); non-static method m1() cannot be referenced from a static context
		
	}
}
