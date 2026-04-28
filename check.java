package day3;

public class check {
	
	public static int EdCount(int num) {
		int Even = 0 ;
		int digit;
		for(int t =num; t>0;t= t/10) {
			digit = t%10;
			if(digit%2 ==0) {
				Even = Even +1;
			}
		}
		return Even;
	}
	
	
	public static int OddDCount(int num) {
		int Odd = 0 ;
		int digit;
		for(int t =num; t>0;t= t/10) {
			digit = t%10;
			if(digit%2 !=0) {
				Odd = Odd +1;
			}
		}
		return Odd;
	}
	
	
	public static int EdSum(int num) {
		int digit;
		int EvenSum =0;
		for(int t =num; t>0;t= t/10) {
			digit = t%10;
			if(digit%2 ==0) {
				
				EvenSum= EvenSum+digit;
			}
			
		}
		return EvenSum;
	}
	
	public static int OddDSum(int num) {
		int digit;
		int OddSum =0;
		for(int t =num; t>0;t= t/10) {
			digit = t%10;
			if(digit%2 !=0) {
				
				OddSum= OddSum+digit;
			}
			
		}
		return OddSum;
	}
	
	
	public static void isBeautifullNo(int num) {
		if(num>0) {
			if(EdCount(num) == OddDCount(num)) {
				System.out.println("Its a Beautiful NO");
			}
			else {
				System.out.println("Its not a Beautiful NO");
			}
		}
	}
	
	public static void isSuperno(int num) {
		if(num > 0) {
			if(OddDSum(num) ==EdSum(num)) {
				System.out.println("Yes its a SuperNO");
			}
			else {
				System.out.println("NO its not a SuperNO");
			}
		}
	}
}
