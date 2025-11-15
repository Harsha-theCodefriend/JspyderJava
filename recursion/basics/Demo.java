
class Demo
{
	public static void main(String[] args) 
	{
		m1(1);
	}
	static void m1(int i){
		System.out.println(i);
		if (i>=3) return;
		m1(i+1);
		System.out.println("m1 ends");
	}
}

class Demo1
{
	public static void main(String [] args){
		m1(1);
	}
	static void m1(int i){
		System.out.println(i);
		if (i>=3)
		{
			return;
		}
		m1(i+1);
		System.out.println("_------"
			);
		System.out.println(i);
	}
}