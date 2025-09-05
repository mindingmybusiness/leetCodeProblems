package beginnersbook.com;

public class Sorting {
	
	public static void main(String args[]) {
		int[] arr = {5,4,3,2,1};
		ascendingSort(arr);
		for(int i=0;i<=arr.length-1;i++) {
			System.out.print(arr[i]+ " ");
		}
	}

	public static void ascendingSort(int array[]) {
		for(int i=0;i<=array.length-1;i++) {
			for(int j=i+1;j<=array.length-1;j++) {
				if(array[j]<array[i]) {
					int temp = array[i];
					array[i] = array[j];
					array[j] = temp;
				}
			}
		}
	}
}
