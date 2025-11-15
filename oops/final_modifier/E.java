//final keyword view in  static variable 
class E
{
	final static int i=30;
	public static void main(String[] args) 
	{
		System.out.println(E.i); // 30
	}
}

class C
{
	final static  int i ;
	static {
		i=10;
	}
	public static void main(String [] args)
	{
		
		System.out.println(C.i);
	}
}


//final keyword view in non static variable 
 class D
 {
	 final int i;
	 {
		i=100;
	 }
	public static void main(String [] args)
	{
		D d1=new D();
		System.out.println(d1.i);
	}
 }
 
 class F
 {
	 //final int i;//---CTE---variable i not initialized in the default constructor
 }