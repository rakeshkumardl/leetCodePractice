package com.methodconcept;

public class Calaculation {
	
	
	public double calculateAddition( double x , double y) {
		
		return   x + y ;
		
	}
	
	public double calculateSubstraction(double x , double y) {
		return x - y ;
		
	}
	
	public double calculateMultiplication(double x , double y) {
		return x * y ;
		
	}
	
	public double calculateDivisionn(double x , double y) {
		return x / y ;
		
	}
	
	public double calculateModulus(double x , double y) {
		return x % y ;
		
		
	}
	
	
	public static void main(String[] args) {
		
		Calaculation cal  = new Calaculation();
		
		double addition = cal.calculateAddition(30.0, 40.0);
		System.out.println("Addition Value: " +addition);
		
		double subscraction = cal.calculateSubstraction(70.0, addition);
		System.out.println("Substruction Value: "+subscraction);
		
		double division = cal.calculateDivisionn(20.0, 5.0);
		System.out.println("Divsion Value: "+division);
		
		double modulus = cal.calculateModulus(83.0, 8.0);
		System.out.println("Modulus Value: "+modulus);
		
		
	}
	

}
