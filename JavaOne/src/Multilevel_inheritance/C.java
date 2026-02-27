package Multilevel_inheritance;

public class C extends B {

	public  void three() {
		System.out.println("this is cls C");
		


	}
	
	public static void main(String[] args) {
		C obj= new C();
		obj.one();
		obj.two();
		obj.three();
	}

}
