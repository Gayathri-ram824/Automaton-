package Works;

import java.util.Scanner;

public class Student5num_divisible_by5ornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//write a pro to check whether a number is divisible  by 5 but not by 10(if - else)
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a num");
		int num= sc.nextInt();
		if(num%5==0&&num%10!=0) {
			System.out.println(num+"divisible by 5 but not by 10");
		
		}
		else{
			System.out.println(num+"not satisfy conditions");
		}

	}

}
