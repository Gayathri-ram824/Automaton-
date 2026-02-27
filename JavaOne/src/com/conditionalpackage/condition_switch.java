package com.conditionalpackage;

import java.util.Scanner;

public class condition_switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter Day");
		
		int day= scanner.nextInt();

		//int day = 8;
		switch (day) {
		case 1:
		System.out.println("Monday");
		break;
		case 2:
		System.out.println("Tuesday");
		break;
		case 3:
		System.out.println("Wednesday");
		break;
		case 4:
		System.out.println("Thursday");
		break;
		case 5:
		System.out.println("Friday");
		break;
		default:
		System.out.println("Holiday");
		}

	}

}
