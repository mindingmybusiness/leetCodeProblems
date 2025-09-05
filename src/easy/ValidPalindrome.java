package easy;

public class ValidPalindrome {

	public static void main(String args[]) {
		System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
	}

	public static boolean isPalindrome(String s) {
		s = s.toLowerCase();

		int left = 0;
		int right = s.length() - 1;

		while (left <= right) {
			char cf = s.charAt(left);
			char cl = s.charAt(right);

			if (!Character.isLetterOrDigit(cf)) {
				left++;
			}else if (!Character.isLetterOrDigit(cl)) {
				right--;
			} else {
				if (cf != cl) {
					return false;
				}
				left++;
				right--;
			}
			
		}
		return true;
	}
}
