package leetCodePractice;

import java.util.Arrays;

public class LargestNumberofAnInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int input [] = {3,30,34,5,9};
		String res = largestNumber(input);
		System.out.println(res);

	}
	public static String largestNumber(int[] nums) {
		
		int n = nums.length;
		
		 String res = "" ;
		
	
		
		for (int i =n-1; i>=0;i--)
		 
//		 while(n>=0)
		{
			
				
				res = res+Integer.toString(nums[i]);
				
				
//				n--;
				
						
		}
		
		
		return res;
    }
}


//Input: nums = [3,30,34,5,9]
//Output: "9534330"