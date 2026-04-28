package day4;


import java.util.Scanner;
public class javaApp {
	public static void execution() {
	Scanner S = new Scanner(System.in);
	System.out.println("enter characters");
	char s= S.next().charAt(0);
	char e= S.next().charAt(0);
	//Character.Charv(c);
	Character.displaySeries(s, e);
	S.close();
}
}

 