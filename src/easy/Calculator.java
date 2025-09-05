package easy;

public class Calculator {
	
	public static void main(String args[]) {
		System.out.println(calculate(100,'*',4));
	}
	
	public static int calculate(int x, char c, int y ) {
		int result = -1;
		switch(c){
			case '+': 
				result = x+y;
				break;
			case '-':
				result = x-y;
				break;
			case '*':
				result = x*y;
				break;
			case '/':
				if(x>y) 
				result = x/y;
				else
				result = -1;
				break;
		}
		return result;
	}

}
