package easy.arrays;

import java.util.Arrays;
import java.util.Random;

public class TwoSum {

	public static void main(String args[]) {
		int[] myArray = { 6, 3,4,9,11 };
		int[] solution = twoSum(myArray, 7);
		System.out.println(Arrays.toString(solution));
	}

	public static int[] twoSum(int[] nums, int target) {

		int[] sol = new int[2];

		for (int i = 0; i <= nums.length - 1; i++) {
			for (int j = i+1; j <= nums.length - 1; j++) {
				if (nums[i] + nums[j] == target) {
					sol[0] = i;
					sol[1] = j;
				}
			}
		}

		return sol;
	}

	public static int[] getRandomArray(int len) {
		Random random = new Random();
		int[] randomArray = new int[len];

		for (int i = 0; i <= len - 1; i++) {
			randomArray[i] = random.nextInt(100);
		}

		return randomArray;
	}

}
