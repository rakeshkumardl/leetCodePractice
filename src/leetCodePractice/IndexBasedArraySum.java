package leetCodePractice;

public class IndexBasedArraySum {
	
	private static int arr [] = {1,2,3,4,5,8,9,10};

	public static void main(String[] args) {
		
		
		
		
		int result = sumRange(3,4);
		
		System.out.println(result);

	}
	
	public IndexBasedArraySum(int[] nums) {
		arr = nums;
	}
	
	
	public static int sumRange(int left, int right) {
		
		int sum =0;
		
		for(int i = left; i<=right;i++) {
			
			sum = sum + arr[i];
		}
		
		return sum;
		
	}
}
