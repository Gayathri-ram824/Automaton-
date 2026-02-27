package com.conditionalpackage;

public class finding_grades {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int mark=49;
		if (mark<50) {
			System.out.println("failed");
		}
		else if ( mark>=50 && mark<60 ) {
			System.out.println("E");
		}
		else if ( mark>=60 && mark<70) {
			System.out.println("D");
		}
		else if ( mark>=70 && mark<80) {
			System.out.println("C");
		}
		else if ( mark>=80 && mark<90) {
			System.out.println("B");
		}
		else if ( mark>=90 && mark<100) {
			System.out.println("A");
		}
		else {
			System.out.println("invalid");
		}

	}

}
