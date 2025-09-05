package easy.string;

import java.util.HashMap;

public class Anagram2 {
	
	public static void main(String[] args) {
		
	}
	
	public static boolean isAnagram(String s, String t) {
		boolean value = false;
		
		HashMap<Character, Integer> mapS = new HashMap<Character,Integer>();
		HashMap<Character, Integer> mapT = new HashMap<Character,Integer>();

		char[] charS = s.toCharArray();
		char[] charT = t.toCharArray();
		int countS = 0;
		int countT = 0;
		for(char c:charS) {
			if(mapS.containsKey(c)) {
				countS++;
			}
			mapS.put(c, countS);
		}
		for(char c:charT) {
			if(mapT.containsKey(c)) {
				countT++;
			}
			mapT.put(c, countT);
		}
		
		
		
		return value;
	}

}
