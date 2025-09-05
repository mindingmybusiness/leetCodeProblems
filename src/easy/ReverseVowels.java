package easy;

public class ReverseVowels {
	
	public static void main(String[] args) {
//		System.out.println(reverseVowels("leetcode"));
		System.out.println(reverseVowels("IceCreAm"));
	}
	
	public static String reverseVowels(String s) {
		
		char[] oldString = s.toCharArray();
		
		int begin = 0;
		int end = oldString.length-1;
		
		while(begin < end) {
			if(oldString[begin] == 'a' || oldString[begin] == 'e' || oldString[begin]== 'i' || oldString[begin] =='o' || oldString[begin]=='u' || oldString[begin] == 'A' || oldString[begin]=='E'||oldString[begin]=='I'|| oldString[begin]=='O'|| oldString[begin]=='U') {
				char temp = oldString[begin];
				if(oldString[end]=='a' || oldString[end] == 'e' || oldString[end]== 'i' || oldString[end]=='o' || oldString[end]=='u' || oldString[end]=='A'||oldString[end]=='E'||oldString[end]=='I'||oldString[end]=='O'||oldString[end]=='U') {
					oldString[begin] = oldString[end];
					oldString[end] = temp;
				}
				
			}
			begin++;
			end--;
		}
		String ret = "";
		for(int i=0;i<=oldString.length-1;i++) {
			ret = ret+oldString[i];
		}
		return ret;
	}

}
