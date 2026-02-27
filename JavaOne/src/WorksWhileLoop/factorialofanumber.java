package WorksWhileLoop;

public class factorialofanumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//while loop to find the factorial of a number.
		int n = 5;
		int fact = 1;
		while (n > 0) {
		    fact *= n;
		    n--;
		}
		System.out.println("Factorial = " + fact);

	}

}
