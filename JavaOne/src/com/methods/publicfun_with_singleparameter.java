package com.methods;

public class publicfun_with_singleparameter {
	public void func() {
		System.out.println("hello");
	}
	public void myMethod(String fname) {
		System.out.println(fname+"Gayathri");

	}
	public static void main(String[] args) {
		publicfun_with_singleparameter obj =new publicfun_with_singleparameter();
		obj.myMethod("Liam");
		obj.myMethod("jemini");
		obj.func();
		

	}

}
