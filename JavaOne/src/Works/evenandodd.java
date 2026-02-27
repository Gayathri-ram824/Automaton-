package Works;

import java.util.Scanner;

public class evenandodd {
	//Even & Odd Numbers
//	Write a program to print all numbers from 1 to n. For each
	//number, check and print whether it is Even or Odd.

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		 // Input the value of n
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        // Loop from 1 to n
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is Even");
            } else {
                System.out.println(i + " is Odd");
            }
        }

        sc.close();

	}

}
