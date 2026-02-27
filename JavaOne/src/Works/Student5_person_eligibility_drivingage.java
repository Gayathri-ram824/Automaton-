package Works;

import java.util.Scanner;

public class Student5_person_eligibility_drivingage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a pro to check whether a person eligible for driving : age>18 and has license: nested if
		Scanner sc = new Scanner(System.in);
		System.out.println("enter Age:");
		int age= sc.nextInt();
		System.out.println("Do you have Driving licence?(Yes/No)");
		String haslicence= sc.next();
		
		if (age>18) {
			if(haslicence.equalsIgnoreCase("Yes")) {
				System.out.println(" you are eligible");
			}else {
				System.out.println("not eligible");
			}
		}
		else {
			System.out.println("not eligible");

		}

	}

}
