package day3;

import java.util.Scanner;
public class javaApp {
	public static void execution() {
		System.out.println("enter no");
		Scanner s = new Scanner(System.in);
		int num= s.nextInt();
		check.isBeautifullNo(num);
		check.isSuperno(num);
		s.close();
	}	
}
