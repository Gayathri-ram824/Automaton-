package Worksinheritace;

public class marks extends Student{
	int math = 85;
	int science =90;
	public void display() {
		System.out.println("Name:"+name);
		System.out.println("Roll No:"+rollno);
		System.out.println("Total Marks:"+ (math+science));


	}

}
