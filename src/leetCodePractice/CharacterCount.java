package leetCodePractice;

public class CharacterCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int res =  solve("Bosscoder Academy",'a');
		
		System.out.println(res);

	}
	public static int solve(String word,char c) {
		
		
		int count = 0;
		
		
		for (int i=0;i<word.length();i++) {
			
			
			if(word.toLowerCase().charAt(i)==c) {
				count ++;
			}
			
		}
		return count;
		
  }
}
