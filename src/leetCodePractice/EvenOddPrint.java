package leetCodePractice;

public class EvenOddPrint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String result = check(12);
		
		System.out.println(result);
	}
	
	public static String check(int n){
		
		if((n&1) ==0) {
			
			return "even Number"; 
		}
		
		else return "odd Number"; 
			
	    }

}


