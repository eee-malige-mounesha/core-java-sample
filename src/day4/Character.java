package day4;

public class Character {
	
	/*
	public static void Charv(char c) {
		if(c >= '0' && c<='9') {
			if(c=='2'&& c=='4' && c =='6' && c=='8') {
				System.out.println("even digit");
			}
			else if(c=='1'&& c=='3' && c =='5' && c=='7' && c =='9') {
				System.out.println("odd digit");
			}
		}
		else if(c >= 'A' && c<='Z') {
			if(c=='A'&& c=='E' && c =='I' && c=='O' && c =='U') {
				System.out.println(" upper VOWEL ALphabet ");
			}
			else  {
				System.out.println("upper cansonant alphabet");
			}
		}
		else if(c >= 'a' && c<='z') {
			if(c=='a'&& c=='e' && c =='i' && c=='o' && c =='u') {
				System.out.println("lower VOWEL ALphabet ");
			}
			else  {
				System.out.println(" lower cansonant alphabet");
			}
		}
		else {
			System.out.println("symbol");
		}
	}
	*/
	
	
	public static void displaySeries(char s, char e) {
		if(s<e) {
			System.out.println("Farward series");
			for(char c=s;c<=e;c++) {
				System.out.println(c+" ");
			}
		}
		else if(s>e){
			System.out.println("Backeard series");
			for(char c=s; c>= e;c--) {
				System.out.println(c+" ");
			}
		}
		else {
			System.out.println("invalid series!");
		}
		
	}
}
