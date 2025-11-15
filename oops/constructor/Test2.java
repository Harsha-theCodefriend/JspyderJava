//for class B ,java adds default constuctor
class B
{
}

//for the class C ,java does not add default constuctor- cause there is already a constructor in it 
class C
{
	C(int i)
	{
		//code
		System.out.println(i);
	}
}

class Test2 
{
	public static void main(String[] args) 
	{
		new B();
		new C(10);
		//new C(); // compile time error
	}
}
