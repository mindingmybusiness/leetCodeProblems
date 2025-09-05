package beginnersbook.com;

public class NumOfElements {
	
	public static void main(String args[]) {
		int[] array = {1,2,3,4,12,34,254,232,443,53};
//		System.out.println(numberOfElements(array));
//		System.out.println(avg(array));
		System.out.println(revArr(array));
	}
	
	public static int numberOfElements(int[] array) {
		return array.length;
	}
	
	public static int avg(int[] array) {
		int sum =0 ;
		for(int i=0;i<array.length;i++) {
			sum += array[i];
		}
		return (sum/array.length);
	}
	
	public static int[] revArr(int[] array) {
		int startCount =0;
		int endCount = array.length-1;
		int middle = 0;
		if(array.length %2 == 0) {
			middle = array.length/2;
		}else {
			middle = (array.length/2)+1;
		}
		
		while(startCount < middle) {
			int temp = array[startCount];
			array[startCount] = array[endCount];
			array[endCount] = temp;
			startCount++;
			endCount--;
		}
		
		for(int i=0;i<=array.length-1;i++) {
			System.out.print(array[i]+ " ");
		}
		return array;
	}

}
