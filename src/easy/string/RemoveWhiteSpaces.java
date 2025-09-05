package easy.string;

public class RemoveWhiteSpaces {
	
	public static void main(String args[]) {
		System.out.println(removeWhiteSpaces("   My name is Shubha   "));
	}
	
	public static String removeWhiteSpaces(String str) {
		String newString = str.strip();
		String[] myData = newString.split(" ");
		StringBuilder myDataAsString = new StringBuilder();
		for(int i =0;i<=myData.length-1;i++) {
			myDataAsString.append(myData[i]);
		}
		return myDataAsString.toString();
	}

}
