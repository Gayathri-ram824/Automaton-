package com.loop;

public class nestedfor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=2;i++) {//outer loop
			System.out.println("Outer:" +i);//2 time execution
			for(int j=1;j<=3;j++) {//outer loop
				System.out.println("Inner:" +j);	
		}
		
		}

	}

}
//mind the brackets