class Student
{
	String name;
	long phoneNum;
	static int count;
	Student(String n,long p)
	{
		name=n;
		phoneNum=p;
		count++;
	}
	void display(){
		System.out.println("Name = "+name);
		System.out.println("Phone NUmber = "+phoneNum);
		System.out.println("--------------");
	}
	
}

class Test3 
{
	public static void main(String[] args) 
	{
		Student s1=new Student("deeepika",2345678);
		Student s2=new Student("alia",859400393);
		
		System.out.println("Number of students = "+Student.count);
		
		s1.display();
		s2.display();
	}
}
 