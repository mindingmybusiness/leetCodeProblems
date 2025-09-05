package easy.string;

public class StringMerge {
	public static void main(String[] args) {
		System.out.println(mergeAlternately("abcd", "pqrstuv"));
	}

	
	public static String mergeAlternately(String word1, String word2) {
		/*
		 * Get the number of letters both Strings have in common
		 * and iterate through to append characters from both strings
		 */
		char[] newString = new char[(word1.toCharArray().length > word2.toCharArray().length)?word2.toCharArray().length:word1.toCharArray().length];
		String arrayOfChars = "";
		char[] word1chars = word1.toCharArray();
		char[] word2chars = word2.toCharArray();
		for(int i=0;i<newString.length;i++) {
			arrayOfChars = arrayOfChars + word1chars[i]+ word2chars[i];
		}
		/*
		 * Find the largest word and iterate through to the end of the word
		 */
		String bigWord = (word1.toCharArray().length > word2.toCharArray().length)?word1:word2;
		for(int i=newString.length;i<bigWord.length();i++) {
			arrayOfChars = arrayOfChars + bigWord.charAt(i);
		}
		System.out.println(arrayOfChars);
		return arrayOfChars;
		
	}
}
