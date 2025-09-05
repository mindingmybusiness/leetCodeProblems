package easy;

public class SquareRoot {
	
	public static void main(String args[]) {
		System.out.println(mySqrt(8));
	}
	
	public static int mySqrt(int x) {
		int sqrt= 0;
		for(double i=1;i<=x/2;i++) {
			if(Math.round(i*i) == x) {
				sqrt = (int)i;
			}
		}
		return sqrt;
	}

}
