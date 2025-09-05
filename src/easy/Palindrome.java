package easy;

public class Palindrome {
	
	public static void main(String args[]) {
		
		System.out.println(isPalindrome(101));
		System.out.println(isPalindrome(-100));
		System.out.println(isPalindrome(2000));
		
		
	}
	
	public static boolean isPalindrome(int x) {
		int number = x;
		
		if(x < 0) {
			return false;
		}
		
		int reverse = 0;
		while(x !=0) {
			int temp = x%10;
			reverse = (reverse *10)+ temp;
			x = x/10;
		}
		if(reverse == number) {
			return true;
		}else {
			return false;
		}
	}

}
