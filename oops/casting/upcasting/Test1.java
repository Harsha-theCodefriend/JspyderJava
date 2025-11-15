class Demo1
{
	
}
class Demo2 extends Demo1
{
}
class Demo3 extends Demo1
{
}




class  Test1
{
	public static void main(String[] args) 
	{
		Demo1 d1=(Demo1)new Demo2();//expicitly upcasting
		Demo1 d2=new Demo3(); // upcasting ,implicitly done by java 
	}
}
