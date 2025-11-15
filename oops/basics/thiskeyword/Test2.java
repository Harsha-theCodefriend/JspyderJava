//usage of this in the context of methods -- usage is limited because we can also call methods directly -- gives same working 

class C
{
	int i;
	int j;
	void m1()
	{
		System.out.println(this.i);
		this.m2(); 
	}
	void m2(){
	
		System.out.println(this.j);
	}
}

class Test2
{
	public static void main(String[] args) 
	{
		C c1=new C();
		c1.i=10;
		c1.j=20;
		c1.m1();
	}
}
