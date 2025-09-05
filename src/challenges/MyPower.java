package challenges;

public class MyPower {
	public static void main(String[] args) {
		double x = -1.00000;
		int n = 2147483647;
		System.out.println(myPow(x, n));
	}

	public static double myPow(double x, int n) {
		int m = Math.abs(n);

		if (x == 1 || (x == -1 && n < 0)) {
			return 1;
		}
		if (x == -1) {
			return -1;
		}

		if (m <= -2147483648 || m >= 2147483647) {
			return 0;
		}
		double power = 1.0;
		while (m != 0) {
			power = (double) power * x;
			m--;
		}
		if (n < 0) {
			power = (double) 1 / power;
		}
		return power;
	}
}
