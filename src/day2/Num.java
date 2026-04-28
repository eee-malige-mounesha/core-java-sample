package day2;


public class Num {
	public static int DigitsCount(int num) {
		int count = 0;
		for(int t = num; t>0;t=t/10) {
			count++;
			
		}
		return count;
	}
	
	
	public static int DigitSum(int num) {
		int sum =0;
		int digit;
		for(int t = num; t>0; t=t/10) {
			 digit= t%10;
		 	sum = sum+digit;
		 	
		}
		return sum;
		
	}
	
	public static int DigitsProduct(int num) {
		int product =1;
		int digit;
		for(int t = num; t>0; t=t/10) {
			digit = t%10;
			product = product*digit;
		}
		return product;
	}
	
	public static void Digit(int num) {
		int digit;
		for(int t = num; t>0; t=t/10) {
			digit = t%10;
			System.out.println(digit);
		}
		
	}
	
	public static void isAutobiographicalnum(int num) {
		if(num>0) {
			if(DigitsCount(num) == DigitSum( num)) {
				System.out.println("YES it is Autobiographical number");
			}
			else {
				System.out.println("NO its not a Autobiographical number");
			}
		}
		else {
			System.out.println("Not a valid Number");	
		}
	}
	public static void isSPY(int num) {
		if(DigitSum(num)==DigitsProduct( num)) {
			System.out.println("YES its a SPY");
			
		}
		else {
			System.out.println("NO its not a spy");
		}
	}

}
