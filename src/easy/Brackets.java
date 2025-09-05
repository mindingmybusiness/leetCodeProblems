package easy;

public class Brackets {
	
	/*
	 * input - 3[a]2[bc] --- output - aaabcbc
	 * input - 3[a2[c]] --- output - accaccacc
	 */
	
	public static void main(String[] args) {
		String str = "3[a]2[bc]";
		fullForm(str);
	}
	
	public static void fullForm(String shortForm) {
		char[] fullForm = new char[shortForm.length()];
		char[] shortFormValues =shortForm.toCharArray();
		int count = 0;
		
		for(int i=0;i<shortFormValues.length;i++) {
			if(shortFormValues[i] == '[') {
				int value = i;
				for(int j=0;j<shortFormValues.length;j++) {
					if(shortFormValues[i] == ']') {
						int nextVal = j;
					}
				}
				
			}
		}
		
		for(int i=0;i<fullForm.length;i++) {
			System.out.print(fullForm[i]);
		}
		
		
	}

}
