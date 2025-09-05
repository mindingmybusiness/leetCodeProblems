package easy.string;

public class MergeStringsAl {
	public static void main(String[] args) {
		String word1 = "ab";
		String word2 = "pqrs";
		System.out.println(mergeAlternately(word1, word2));
		
	}
	
	public static String mergeAlternately(String word1, String word2) {
		 StringBuilder merged = new StringBuilder();
	     int maxLength = Math.max(word1.length(), word2.length());
	     for(int i=0;i<maxLength;i++) {
	    	 if (i < word1.length()) {
	                merged.append(word1.charAt(i));
	            }
	            if (i < word2.length()) {
	                merged.append(word2.charAt(i));
	            }
	     }
	     
	     return merged.toString();
	}

}
