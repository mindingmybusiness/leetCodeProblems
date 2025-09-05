package beginnersbook.com;

public class freq {
	
	public static void main(String args[]) {
		int[] array = {1,2,1,2,1,3,4,4,3,5,6,6,7};
		
		int[] updatedArr = new int[array.length];
		int counted =-1;
		for(int i=0;i< array.length;i++) {
			int count =1;
			for(int j=i+1;j<array.length;j++) {
				if(array[i] == array[j]) {
					count++;
					updatedArr[j] = counted;
				}
			}
			if(updatedArr[i] != counted) {
				updatedArr[i] = count;
			}
		}
		
		for(int i=0;i< updatedArr.length;i++) {
			if(updatedArr[i] != counted) {
				 System.out.println(array[i] +" element " + updatedArr[i] + " frequency");
			}
		}
	}

}
