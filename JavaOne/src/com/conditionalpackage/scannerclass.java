package com.conditionalpackage;

import java.util.Scanner;

public class scannerclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Num1=");
		int a = scanner.nextInt();
		//we can create a new scannerinput with diff oject name
		System.out.println("Enter Num2=");
		int b = scanner.nextInt();
		
		
		
		System.out.println("the value Num1:"+a);
		System.out.println("the value Num2:"+b);
        
		if (a<b) {
			System.out.println("Num2 is grater than Num1..");
		}
		else {
		    System.out.println("Num1 is grater than Num2..");
	    	}

	}

}
