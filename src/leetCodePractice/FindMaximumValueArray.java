package leetCodePractice;

public class FindMaximumValueArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array [] = {10, 3, 2, 3, 1, 2, 4, 5, 5, 6, 4};
	int result =	 solve(array);
	
	System.out.println(result);
	}
	
	public static int solve(int[]  input){
		
		
		int maxVal = input[0];
		for(int i=1;i<input.length;i++) {
			if(input[i] > maxVal) {
				
				maxVal = input[i];
			}
		
	        
	    }
		return maxVal;
	}

}
