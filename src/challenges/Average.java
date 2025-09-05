package challenges;

public class Average {
	
	public static void main(String[] args) {
		int[] money = {1000,2000,3000};
		System.out.println(average(money));
	}

	public static double average(int[] salary) {
		double avg = 0;
		int count=0;
		int max =0;
		int min =salary[0];
		for(int i=0;i<salary.length;i++) {
			if(salary[i] >= max) {
				max = salary[i];
			}
			if(salary[i] <= min) {
				min = salary[i];
			}
			avg += salary[i];
		}
		System.out.println(min);
		System.out.println(max);
		
		avg = avg/(salary.length-2);
		
		return avg;
	}

}
