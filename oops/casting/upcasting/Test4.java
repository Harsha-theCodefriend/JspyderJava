//example for why use upcasting?


//Base class for cars
class Car 
{
}
class Benz extends Car
{
	String cname="Benz";
}
class Audi extends Car
{
	String cname="AUdi";
}

//driver class to drive any cars
class Drive
{
	void drive(Car c,String cname){
		
		System.out.println("Driving "+cname+" logic executed ");
	}
}


class Test4 
{
	public static void main(String[] args) 
	{
		Benz b1=new Benz();
		
		Audi a1=new Audi();
		
		
		Drive d1=new Drive();
		d1.drive(b1,b1.cname);    
		d1.drive (a1,a1.cname);
	}
}
