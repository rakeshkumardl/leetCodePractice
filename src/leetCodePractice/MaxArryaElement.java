package leetCodePractice;

public class MaxArryaElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {1,5,8,9,7};
		
		int maxele = maxArrayElement(arr);
		
		System.out.println(maxele);

	}

	
	public static int maxArrayElement(int [] input) {
		
		
		int maxElement = input[0];
		
		for(int i =1;i<input.length;i++) {
			
			if( input[i] >maxElement) {
				
				maxElement = input[i];
			}
			
		}
			
			return maxElement;
			
		
		
		
	}
}
