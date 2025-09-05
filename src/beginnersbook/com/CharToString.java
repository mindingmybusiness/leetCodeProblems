package beginnersbook.com;

public class CharToString {
	
	public static void main(String args[]) {
		char[] ch = { 'a','e','i','o','u'};
		System.out.println(charToStr(ch));
	}
	
	public static String charToStr(char[] ch) {
		StringBuilder sb = new StringBuilder();
		for(char c:ch) {
			sb.append(c);
		}
		return sb.toString();
	}

}
