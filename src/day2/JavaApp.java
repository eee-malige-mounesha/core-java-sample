package day2;

import java.util.Scanner;

public class JavaApp {
	public static void execution() {
		Scanner s = new Scanner(System.in);
		System.out.println("enter num");
		int num = s.nextInt();
		Num.isSPY(num);
		
//		Num.isAutobiographicalnum(num);
		/*
		Num.DigitsCount(num);
		Num.DigitSum(num);
		Num.DigitsProduct(num);
		Num.Digit(num);*/
		s.close();
	}
	

}