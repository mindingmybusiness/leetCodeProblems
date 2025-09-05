package easy.arrays;

public class Distinct {
	
	public static void main(String args[]) {
		int[] arr = {1,2,3,4,5};
		System.out.println(containsDuplicate(arr));
	}


	public static boolean containsDuplicate(int[] nums) {
		for(int i=0;i<=nums.length-1;i++) {
			for(int j=i+1;j<=nums.length-1;j++) {
				int num = nums[i];
				if(num == nums[j]) {
					return true;
				}
			}
		}
		return false;
				
	}

}
