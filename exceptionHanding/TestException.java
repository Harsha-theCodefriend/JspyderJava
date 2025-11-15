import java.io.*;

class AgeInvalidException extends Exception
{
	public AgeInvalidException(String message){
		super(message);//call the parent constructor
	}
}





public class  TestException 
{
	public static void checkAge(int age) throws AgeInvalidException
	{
		if (age<18)
		{
			throw new AgeInvalidException("age must be 18 or above to register");
		}
		System.out.println("Age is valid .Registration succesfull");
	}
	
	
	
	public static void main(String[] args) 
	{
		try{
			checkAge(16);
		}
		catch(AgeInvalidException e){
			System.out.println("Catch exception: "+e.getMessage());
		}
		System.out.println("Program continue normall....");
	}
}
