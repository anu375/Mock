package Mock;

import java.util.Arrays;

public class First
{

	public static void main(String[] args)
	{
		
		int arr[] = {0,1,2,3,0,4,5,0};
		
		int[] arr2=new int[arr.length];
		
		int count=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i] !=0)
			{
				 arr2[count++]=arr[i];
			}
		}
		
		System.out.println(Arrays.toString(arr2));
	}

}
