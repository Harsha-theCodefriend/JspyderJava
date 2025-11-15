class Emp
{
	final int id;
	static int num=100;
	{
		id=num++;
	}
}



class Test2 
{
	public static void main(String[] args) 
	{
		Emp e1=new Emp();
		Emp e2=new Emp();
		System.out.println(e1.id);
		System.out.println(e2.id);
		
	} 
}
