package easy.arrays;

public class MoveZeros {
	
	public static void main(String[] args) {
		
		String s = "Hello";
		
		System.out.println(s.toLowerCase());
		int[] array = {0,1,3,0,2,0};
		moveZeroes(array);
		for(int i=0;i<array.length;i++) {
			System.out.print(array[i]+" ");
		}
		
	}
	
	public static void moveZeroes(int[] nums) {
		int count =0;
		int zeroCounter = 0;
		for(int i=0;i<nums.length;i++) {
			if(nums[i] == 0) {
				zeroCounter++;
			}else {
				nums[count] = nums[i];
				count++;
			}
		}
		while(zeroCounter > 0) {
			nums[count] = 0;
			zeroCounter--;
			count++;
		}	
	}

}
