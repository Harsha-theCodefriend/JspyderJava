class A
{
	//constuctor
	A()
	{
		System.out.println("constructor");
	}
}

class Test1
{
	public static void main(String[] args) 
	{
		new A();
		System.out.println("---------");
		new A();
	}
}
