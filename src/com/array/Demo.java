package com.array;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Demo {
	public static void main(String[] args) {
		
		int x =10;
		
		int marks[] = new int [5];
		
		marks[0] = 10 ;
		marks[1] = 20 ;
		marks[2] = 30 ;
		marks[3] = 40 ;
		marks[4] = 50 ;
		
		for (int i =0;i<marks.length;i++)
		{
			
			if(marks[i]==20) {
				System.out.println("Grade of Student D :" + marks[i]);
			}
			
			else if(marks[i]==30) {
				System.out.println("Grade of Student C :" + marks[i]);
			}
			else if(marks[i]==40) {
				System.out.println("Grade of Student B :" + marks[i]);
			}
			else if(marks[i]==50) {
				System.out.println("Grade of Student A :" + marks[i]);
			}
			
			else
			{
				System.out.println("Fail Student Marks :"+ marks[i]);	
			}
			
		}
		
	}

}
