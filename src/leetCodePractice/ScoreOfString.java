package leetCodePractice;

import java.math.BigInteger;

public class ScoreOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int score = scoreOfString("Love");
		
		System.out.println(score);

	}
public static int scoreOfString(String s) {
        
//	 String str = "abc";  // or anything else

	    int res =0;
	    for(int i =1;i<s.length();i++) {
	    	int diff = Math.abs(s.charAt(i-1)-s.charAt(i));
	    	
	    	res = res+diff;
	    }
	   
	    
	return res;
    }
}
