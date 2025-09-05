package beginnersbook.com;

import java.util.Arrays;

public class OddAndEven {
	
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5,6,7,8,9,10};
		printEvenPlaceElem(arr);
		System.out.println("_________________________");
		printOddPlaceElem(arr);
		int[] array = Arrays.copyOf(arr, 5);
		for(int i=0;i<=array.length-1;i++) {
			System.out.println(array[i]);
		}
	}
	
	public static void printOddPlaceElem(int arr[]) {
		for(int i=0;i<=arr.length-1;i++) {
			if(i%2 != 0) {
				System.out.print(arr[i] +" ");
			}
		}
	}

	public static void printEvenPlaceElem(int arr[]) {
		for(int i=0;i<=arr.length-1;i++) {
			if(i%2 == 0) {
				System.out.print(arr[i] +" ");
			}
		}
	}
}
