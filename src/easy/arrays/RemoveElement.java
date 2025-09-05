package easy.arrays;

public class RemoveElement {

	public static void main(String[] args) {
		int[] array = {2,2,3,3};
		int val = 3;
		System.out.println(removeElement(array, val));
	}

	public static int removeElement(int[] nums, int val) {
		int k =0;
		int count =0;
		for(int i=0;i<nums.length;i++) {
			if(nums[i] != val) {
				nums[count] = nums[i];
				count++;
			}else {
				nums[i] = 0;
			}
		}
		k=count;
		
		return k;
	}

}
