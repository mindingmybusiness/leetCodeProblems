package challenges;

public class PlusOne {

	public static void main(String[] args) {
		int[] arr = {1,2,9};
		int[] arr1 = plusOne(arr);
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr1[i]);
//		}
	}

	public static int[] plusOne(int[] digits) {
		for (int i = digits.length - 1; i >= 0; i--) {
			if (digits[i] < 9) {
				digits[i]++;
				return digits;
			}
			digits[i] = 0;
		    }

		    digits = new int[digits.length + 1];
		    digits[0] = 1;
		    return digits;
		    }
	}


