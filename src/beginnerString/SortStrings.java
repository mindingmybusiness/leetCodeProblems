package beginnerString;

import java.util.ArrayList;
import java.util.Collections;

public class SortStrings {
	
	public static void main(String args[]) {
		String[] str = { "A","M","N","L","O","T","Z","a","b","c","d"};
		String[] sorted = sort(str);
		for(String s:sorted) {
			System.out.print(s+" ");
		}
		
	}
	
	public static String[] sort(String[] str){
		String[] sorted = new String[str.length];
		
		ArrayList<String> strList = new ArrayList<String>();
		for(String s:str) {
			strList.add(s);
		}
		
		Collections.sort(strList);
		int count =0;
		for(String s: strList) {
			sorted[count] = s;
			count++;
		}
		return sorted;
	}
}
