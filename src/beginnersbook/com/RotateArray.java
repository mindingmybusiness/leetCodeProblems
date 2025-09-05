package beginnersbook.com;

public class RotateArray {
	
	public static void main(String args[]) {
		int[] arr = {1,2,3,4,5};
//		rotateRight(arr, 3);
		leftRotate(arr,3);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}
		
	}

	private static void rotateRight(int[] arr, int pos) {
		while(pos !=0) {
			int temp = arr[arr.length-1];
			
			for(int i=arr.length-1;i>0;i--) {
				arr[i]=arr[i-1];
			}
			
			arr[0] = temp;
			pos--;
		}	
	}
	
	private static void leftRotate(int[] arr, int pos) {
		while(pos !=0) {
			int temp = arr[0];
			for(int i=0;i<arr.length-1;i++) {
				arr[i] = arr[i+1];
			}
			arr[arr.length-1] = temp;
			pos--;
		}
	}

}
