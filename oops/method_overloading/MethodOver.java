/*In a class having two or more than two methods having the same name but differnt in formal arguments or parameters is knows as method overloading */

class MethodOver
{
	public static void main(String[] args) 
	{
		MethodOver.sum(1,2);
		MethodOver.sum(1,2,3);
		MethodOver.sum(1,2,3,4);
	}
		public static void sum(int a,int b){
			System.out.println(a+b);
		}
		public static void sum(int a ,int b,int c){
			System.out.println(a+b+c);
		}
		public static void sum(int a ,int b,int c,int d){
			System.out.println(a+b+c+d);
		}
		
		
	}

