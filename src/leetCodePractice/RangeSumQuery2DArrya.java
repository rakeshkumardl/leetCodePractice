package leetCodePractice;

public class RangeSumQuery2DArrya {
	private static int [][] arr = {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}, {2, 1, 4, 3}, {1, 1, 2, 2}, {1, 2, 2, 4}};
;
	public static void main(String[] args) {
		
		int row1 [] = {3,0,1,4,2}; 
		int row2 [] = {};
		
//		sumRegion();

	}
	
	 public RangeSumQuery2DArrya(int[][] matrix) {
	        arr = matrix;
	    }
	
	public static int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        for (int i =row1 ; i<=row2;i++){
            for (int j = col1;j<=col2;j++){

                sum = sum +arr[i][j];
            }
        }

        return sum;
    }

}
