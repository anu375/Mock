package Mock;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

public class Duplicate_List 
{

	public static void main(String[] args)
	{
		
		List<Integer>list = Arrays.asList(10,10,23,34,56,70,70,70);
		
		List<Integer>list2 = new ArrayList<Integer>();
		
		for(int i=0;i<list.size();i++)
		{
			int counter = 1;
			int k = list.get(i);
			
			for(int j=0;j<list.size();j++)
			{
				if(list.get(j) == k)
				{
					counter++;
				}
				System.out.println(counter);
			}
			if(counter > 2)
			{
				list2.add(k);
			}
		}
		
		System.out.println(list2);
		
		Set<Integer> set = new HashSet<Integer>();
		set.addAll(list2);
		System.out.println(set);
	}

}
