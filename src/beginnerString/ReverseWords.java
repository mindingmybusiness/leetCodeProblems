package beginnerString;

public class ReverseWords {
	
	public static void main(String args[]) {
		String str = "My home is with Vinay";
		System.out.println(revWords(str));
		System.out.println(reverseWordsInside(str));
		
	}
	
	public static String revWords(String str) {
		StringBuilder sb = new StringBuilder();
		String[] words = str.split(" ");
		for(int i=words.length-1;i>=0;i--) {
			sb.append(words[i]);
			sb.append(" ");
		}
		
		return sb.toString();
	}
	
	public static String reverseWordsInside(String str) {
		StringBuilder sb = new StringBuilder();
		String[] words = str.split(" ");
		for(int i=0;i<words.length;i++) {
			sb.append(reverseWord(words[i]));
			sb.append(" ");
		}
		return sb.toString();
	}

	private static char[] reverseWord(String string) {
		char[] letters = string.toCharArray();
		char[] reversedWord = new char[letters.length];
		int count =0;
		for(int i=letters.length-1;i>=0;i--) {
			reversedWord[count] = letters[i];
			count++;
		}
		return reversedWord;
		
	}

}
