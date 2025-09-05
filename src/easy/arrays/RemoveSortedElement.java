package easy.arrays;

import java.util.HashMap;
import java.util.SortedSet;
import java.util.TreeSet;

public class RemoveSortedElement {
	
	public static void main(String[] args) {
		int[] array = {-3,-1,0,0,0,3,3};
		System.out.println(removeDuplicates(array));
	}

	public static int removeDuplicates(int[] nums) {
		HashMap<Integer, Integer> hashmap = new HashMap<Integer,Integer>();
		
		for(int i:nums) {
			if(hashmap.containsKey(i)){
				hashmap.put(i, hashmap.get(i)+1);
				
			}else {
				hashmap.put(i, 1);
			}
		}
		
		int count = 0;
//		for(Map.Entry<Integer,Integer> key: hashmap.entrySet()) {
//		
//			System.out.println(key.getKey() + "value is: " + key.getValue());
//			nums[count] = key.getKey();
//			count++;
//		}
		SortedSet<Integer> keys = new TreeSet<>(hashmap.keySet());
		for (Integer key : keys) { 
		   nums[count] = hashmap.get(key);
		   System.out.println(nums[count]);
		   count++;
		   // do something
		}
		
		
		return count;
		
    }
}
