package leetCodePractice;

public class SumofFirstNNaturalNumbers {

	public static void main(String[] args) {
		
		solve(13); // 1+2+3 =6
		// 4 >> 1+2+3+4 = 10
	}

	
	public static int solve(int n) {
	        
		int result =0;
		
		for(int i =1;i<=n;i++)
		{
			result = result+i;
			
		}
		System.out.println(result);
		
		return result ;
	    }
}
