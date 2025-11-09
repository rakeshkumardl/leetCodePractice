package com.array;

public class AsciiString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		byte ascii [] = {71,72,73,75};
		
		String firstString = new String(ascii);
		System.out.println(firstString);
		
		String secondString = new String (ascii, 1,3  ); // it's range based here 1 is index 1 and 3 is index 3 [1-3]
		
		System.out.println(secondString);
		
		char character [] = {'a','e','i','o','u'};
		
		String thirdString  = new String(character);
		
		String fothString = new String (thirdString);
		
		System.out.println(thirdString);
		System.err.println(fothString);
		
	}

}
