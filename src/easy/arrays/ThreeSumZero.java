package easy.arrays;

import java.util.ArrayList;
import java.util.List;

public class ThreeSumZero {

	public static void main(String[] args) {
		int[] array = { -1, 0, 1, 2, -1, -4 };
		List<List<Integer>> list = threeSum(array);
		for (List<Integer> l : list) {
			for (Integer i : l) {
				System.out.print(i + ", ");
			}
			System.out.println();
		}

	}

	public static List<List<Integer>> threeSum(int[] nums) {
		
		List<List<Integer>> value = new ArrayList<>();
		List<Integer> zeroList = new ArrayList<>();
		for(int i=0;i<nums.length;i++) {
			
			
		}
		
		return value;
		
	}
}
