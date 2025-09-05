package easy.arrays;

public class SearchSortedArray {

	public static void main(String[] args) {
		
		System.out.println(System.currentTimeMillis());
//		int[] array = {10,2,3,4,6,8};
//		int val = 4;
//		System.out.println(search(array, val));
	}

	public static int search(int[] nums, int target) {
		int val = -1;
		for(int i=0;i<nums.length;i++) {
			System.out.println(i + " " + nums[i] + " " +target);
			
			if(nums[i] == target) {
				return i;
			}
		}
		return val;
//this is O(N) complexity but need to do this in O(log N) complexity
	}

}
