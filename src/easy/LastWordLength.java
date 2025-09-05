package easy;

public class LastWordLength {
	
	public static void main(String args[]) {
		System.out.println(lengthOfLastWord("Hello World"));
		System.out.println(lengthOfLastWord("fly me to the moon  "));
	}
	
	public static int lengthOfLastWord(String s) {
		String[] words = s.split(" ");
		int wordLength = 0;
		for(String word: words) {
			wordLength = word.length();
		}
		return wordLength;
 	}

}
