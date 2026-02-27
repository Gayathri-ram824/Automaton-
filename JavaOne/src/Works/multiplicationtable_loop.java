package Works;

import java.util.Scanner;

public class multiplicationtable_loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int number =scanner.nextInt();
		System.out.print("Multiplication Table of "+number+":");
		for (int i=0;i<=10;i++) {
			System.out.println(number+"*"+i+"="+(number*i));

				}

scanner.close();
	}

}
