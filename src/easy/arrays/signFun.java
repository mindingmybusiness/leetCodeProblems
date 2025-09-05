package easy.arrays;

public class signFun {
	public static void main(String[] args) {
		int[] nums = { 9, 72, 34, 29, -49, -22, -77, -17, -66, -75, -44, -30, -24 };
		int sign = arraySign(nums);

		System.out.println(sign);
	}

	public static int arraySign(int[] nums) {
		long product = 1;
		for (long num : nums) {
			product *= num;
			System.out.println(product);
		}

		if (product > 0) {
			return 1;
		} else if (product < 0) {
			return -1;
		} else {
			return 0;
		}
	}


}
