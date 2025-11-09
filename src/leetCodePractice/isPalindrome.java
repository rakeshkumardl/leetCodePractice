package leetCodePractice;

public class isPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean b =isPalindrome(10);
		System.out.println(b);
	}
	
	 public static boolean isPalindrome(int x) {
		 
		 {
				int org = x;
				
				int sum = 0;
				
				while (x>0)
				{
					int d = x %10;
					
					sum = sum*10 + d;
					x = x/10;
					
				}
				
				if(sum == org) {
					return true ;
				}
				else return false;
			} 
	        
	    }

}
