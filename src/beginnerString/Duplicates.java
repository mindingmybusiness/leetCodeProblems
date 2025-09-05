package beginnerString;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Duplicates {
	public static void main(String args[]) {
		countDupChr("ShubhaShubhaa");
	}
	



public static void countDupChr(String str) {
	Map<Character, Integer > map = new HashMap<Character, Integer>();
	char[] chars = str.toCharArray();
	
	for(char c:chars) {
		if(map.containsKey(c)) {
			map.put(c, map.get(c)+1);
		}else {
			map.put(c, 1);
		}
	}
	
	Set<Character> keys = map.keySet();
	for(char c: keys) {
		if(map.get(c) >1) {
			System.out.println("Character "+ c + " Value " + map.get(c));
		}
	}
	
}
}
