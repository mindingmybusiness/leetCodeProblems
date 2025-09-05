package easy;

public class ReverseString {
	
	public static void main(String args[]) {
		
		char[] str = {'h','e','l','l','o'};
		reverseString(str);
	}


	
	 public static void reverseString(char[] s) {
		 
		int i=0;
		int j=s.length-1;
		
		while(i<j) {
			char ch = s[i];
			s[i] = s[j];
			s[j] = ch;
			j--;
			i++;
			
		}
		
		for(int k=0;k<= s.length-1; k++) {
			System.out.print(s[k]+ " ");
		}
	 }
	 
}
