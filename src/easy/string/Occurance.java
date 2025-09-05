package easy.string;

public class Occurance {

	public static void main(String args[]) {
		multiply("246","3343");
		
	}
	
	public int strStr(String haystack, String needle) {
		if(haystack.contains(needle)) {
			return haystack.indexOf(needle);
		}else {
			return -1;
		}
	}
	
	public static void multiply(String num1, String num2) {
		int number1;
		int number2;
		char[] digitsOfNumber1 = num1.toCharArray();
		char[] digitsOfNumber2 = num2.toCharArray();
		System.out.println(digitsOfNumber1);
		System.out.println(digitsOfNumber2);
	}
}
