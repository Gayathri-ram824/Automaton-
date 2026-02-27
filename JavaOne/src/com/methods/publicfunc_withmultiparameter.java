package com.methods;

public class publicfunc_withmultiparameter {
	
	public void myMethod(String fname,String lname) {
			System.out.println(fname +" "+lname);
	}
			public void myMethod2(String fname,String lname,int age) {
			System.out.println(fname +" "+lname+": "+age);
			}
			
			public static void main(String[] args) {
				publicfunc_withmultiparameter X = new publicfunc_withmultiparameter();
			X.myMethod("Liam","ram");
			X.myMethod2("Jenny","aby",20);
			
			
			}

}
