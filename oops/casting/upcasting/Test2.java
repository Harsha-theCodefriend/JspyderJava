class A
{
	void m1(){
		System.out.println("m1 in A");
	}
}
class B extends A
{
	void m2(){
		System.out.println("m2 in B");
	}
}
class C extends A
{
	void m3(){
		System.out.println("m3 in c");
	}
}






class Test2 
{
	public static void main(String[] args) 
	{
		B b1=new B();
		b1.m1();
		b1.m2();
		
		System.out.println("--------");
		
		A a1=b1; //upcasting 
		a1.m1();
		// a1.m2(); -- compile time error(CTE)
		
		System.out.println("---------");
		
		A a2=new C(); // upcasting
		a2.m1();
		// a2.m3(); -- CTE
		
		System.out.println("-----------");
		 
		 C c1=new C();
		 c1.m1();
		 c1.m3();
		
		
	}
}
