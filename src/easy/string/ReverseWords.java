package easy.string;

public class ReverseWords {
	
	public static void main(String args[]) {
		System.out.println(reverseWords("Hello shubha vinay"));
		
	}
	
	public static String reverseWords(String str) {
		String[] words = str.split(" ");
		StringBuilder sb = new StringBuilder();
		for(int i=words.length-1; i>=0;i--) {
			sb.append(words[i]);
			sb.append(" ");
		}
		
		return sb.toString();
	}

}
