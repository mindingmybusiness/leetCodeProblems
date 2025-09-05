package easy.string;

public class Anagram {

	public static void main(String[] args) {
		String s = "ggii";
		String t = "eekk";
		System.out.println(isAnagram(s,t));
	}

	public static boolean isAnagram(String s, String t) {
		boolean value = false;
		char[] sString = s.toCharArray();
		char[] tString = t.toCharArray();
		int lettersInS = 0;
		int lettersInT = 0;
		for(int i=0;i<sString.length;i++) {
			System.out.println(sString[i] +" "+ (int)sString[i]);
			lettersInS += (int)sString[i];
			
		}
		for(int i=0;i<tString.length;i++) {
			System.out.println(tString[i] +" "+ (int)tString[i]);
			lettersInT += (int)tString[i];
			
		}
		System.out.println(lettersInS);
		System.out.println(lettersInT);
		
		if(lettersInS == lettersInT) {
			value = true;
		}
		return value;
		
	}

}
