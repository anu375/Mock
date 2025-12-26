package Mock;

public class Static_Loading 
{

	public static void main(String[] args) 
	{
		
		System.out.println(str.charAt(0));
		System.out.println("Hii");
	}
	
	static private String str = "Null";
	
	static 
	{
		System.out.println("Hello");
	}
	
	static
	{
		System.out.println("HIII");
	}
	

}