package Mock;

import java.util.Arrays;
import java.util.List;

public class Fourth 
{

	public static void main(String[] args) 
	{
		
		List<String>list = Arrays.asList("abc","xyz","abcde","abcdef","a");
		
		list.stream().map(String::length)
		.distinct().sorted().forEach(System.out::println);
	}

}
