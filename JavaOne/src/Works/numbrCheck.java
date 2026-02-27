package Works;

public class numbrCheck {
	public void checkEvenOdd(int num) {
		if (num%2==0)
			System.out.println(num+": even");
		else
			System.out.println(num+": odd");

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		numbrCheck obj=new numbrCheck();
		obj.checkEvenOdd(7);
		obj.checkEvenOdd(12);
		

	}

}
