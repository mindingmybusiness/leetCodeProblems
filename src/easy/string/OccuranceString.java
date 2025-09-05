package easy.string;

public class OccuranceString {
	
	public static void main(String args[]) {
		System.out.println(occuranceInAString("HelloWorld", 'l'));
	}

	public static int occuranceInAString(String str, char ch) {
		char[] charArray = str.toCharArray();
		int[] occurance = new int[str.length()];
		
		int count = 0;
		for(int i=0;i<=charArray.length-1;i++) {
			if(charArray[i] == ch) {
				occurance[i] = 1;
				count++;
			}
		}
		for(int occur:occurance) {
			if(occur == 1) {
				System.out.println(occur);
			}
		}
		return count;
	}
}
