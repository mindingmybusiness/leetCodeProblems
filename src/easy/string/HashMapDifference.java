package easy.string;

import java.util.HashMap;

public class HashMapDifference {

	public static void main(String[] args) {
		System.out.println(findTheDifference("abc", "abcd"));
	}
	
	public static char findTheDifference(String s, String t) {
		char addedChar = t.charAt(0);
		
		HashMap<Character, Character> map = new HashMap<>();
		char[] tString = t.toCharArray();
		char[] sString = s.toCharArray();
		for(int i=0;i<t.toCharArray().length;i++) {
			for(int j=0;j<s.toCharArray().length;j++) {
				map.put(tString[i], sString[j]);
			}
		}
		System.out.println(map);
		return addedChar;
		
	}
}