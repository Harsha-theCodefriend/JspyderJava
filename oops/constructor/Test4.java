class Bike 
{
	String color;
	int regNum;
	private static int count=1000; // it is private static ,because regnum generate whenever the bike object is created ,not by user input
	Bike(String c)
	{
		color=c;
		regNum=count;
		count++;
	}
	void display()
	{
		System.out.println("Num = "+regNum);
		System.out.println("Color = "+color);
		System.out.println("-------------");
	}
}


class Test4 
{
	public static void main(String[] args) 
	{
		Bike b1=new Bike("Black");
		Bike b2 = new Bike ("Red");
		Bike b3=new Bike ("Blue");
		b1.display();
		b2.display();
		b3.display();
	}
}
