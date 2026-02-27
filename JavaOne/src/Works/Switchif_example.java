package Works;

public class Switchif_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 15;

        switch (number /10) {   
            case 0:
                if (number < 5) {
                    System.out.println("Number is less than 5");
                } else {
                    System.out.println("Number is between 5 and 9");
                }
                break;

            case 1:
                if (number < 15) {
                    System.out.println("Number is between 10 and 14");
                } else {
                    System.out.println("Number is 15 to 19");
                }
                break;

            default:
                System.out.println("Number is 20 or greater");
        }

	}

}
