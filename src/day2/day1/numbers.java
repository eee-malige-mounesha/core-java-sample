package day1;


public class numbers {
	public static void digitsCount(int n) {
		int digits =0;
		int count = 0;
		for(int t = digits; t>0; t= t/10) {
			digits = digits/10;
			count = count++;
		}
		System.out.println(count);
	}
}
