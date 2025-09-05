package easy.string;

import java.util.Arrays;

public class FindAddedChar2 {

	public static void main(String[] args) {
		System.out.println(findTheDifference("", "y"));
	}

	public static char findTheDifference(String s, String t) {
		char addedChar = ' ';
		char[] tString = t.toCharArray();
		char[] sString = s.toCharArray();
		int i = 0;
		while(i < tString.length){
			for(int j=0;j<sString.length;j++) {
				if(tString[i] == sString[j]) {
					i++;
				} else {
					addedChar = tString[i];
				}
				if(i==tString.length-1) {
					addedChar = tString[tString.length-1];
				}
			}
			i=tString.length;
		}
		if(tString.length == 1) {
			addedChar = tString[0];
		}
		return addedChar;
	}
}
