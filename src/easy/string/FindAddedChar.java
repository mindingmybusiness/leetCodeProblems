package easy.string;

import java.util.HashMap;
import java.util.Map;

public class FindAddedChar {

	public static void main(String[] args) {
		System.out.println(findTheDifference("xyxz", "xyzxi"));
	}

	public static char findTheDifference(String s, String t) {
		HashMap<Character, Integer> mapS = new HashMap<Character,Integer>();
		HashMap<Character, Integer> mapT = new HashMap<Character,Integer>();

		char addedChar = ' ';
		char[] charS = s.toCharArray();
		char[] charT = t.toCharArray();
		
		for(char c:charS) {
			if (mapS.containsKey(c)) {
                mapS.put(c, mapS.getOrDefault(c,0) + 1);
            } else {
                mapS.put(c, 1);
            }
		}
		for(char c:charT) {
			if (mapT.containsKey(c)) {
                mapT.put(c, mapS.getOrDefault(c,0) + 1);
            } else {
                mapT.put(c, 1);
            }
		}
		
		for (Map.Entry<Character, Integer> entry : mapS.entrySet()) {
			for(Map.Entry<Character, Integer> charsT : mapT.entrySet()) {
				if(entry.getKey().equals(charsT.getKey())) {
					if(!(entry.getValue().equals(charsT.getValue()))) {
						addedChar = charsT.getKey();
					}
				}
			}
		}
		return addedChar;
		
		
	}
}
