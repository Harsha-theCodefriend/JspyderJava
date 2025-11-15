class D
{
	void m1(){
		System.out.println("m1 in D");
	}

}
class E extends D
{
	void m2(){
		System.out.println("m2 in E");
	}
}

class F extends E
{
	void m3(){
		System.out.println("m3 in F");
	}
}





class Test3 
{
	public static void main(String[] args) 
	{
		F f1=new F();
		f1.m1();
		f1.m2();
		f1.m3();
		
		System.out.println("-----------"+f1);
		
		E e1=f1; // upcasting
		e1.m1();
		e1.m2();
		
		System.out.println("-----------"+e1);
		
		D d1=e1; // upcasting
		d1.m1();
		//d1.m2(); ---- cte
		//d1.m3(); ------ CTE
	}
}
