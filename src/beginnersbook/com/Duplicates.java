package beginnersbook.com;

import java.util.ArrayList;

public class Duplicates {
	
	public static void main(String args[]) {
		int[] arr = {1,2,3,4,5,6,2,3,1,0};
//		findDuplicate(arr);
		ArrayList<Integer> array = removeDuplicate(arr);
//		for(int i=0;i<array.length-1;i++) {
//			System.out.print(array[i] + " ");
//		}
		System.out.println(array);
		
	}
	
	
	public static void findDuplicate(int[] arr) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length-1;j++) {
				if(arr[i] == arr[j]) {
					System.out.println(arr[i] + " has duplicates");
				}
			}
		}
	}
	
	public static ArrayList<Integer> removeDuplicate(int[] arr) {
		ArrayList<Integer> newArr = new ArrayList<>();
		int count =0;
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length-1;j++) {
				if(arr[i] == arr[j]) {
					continue;
				}else {
					newArr.add(arr[i]);
				}
			}
		}
		return newArr;
	}

}
