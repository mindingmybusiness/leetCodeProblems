package challenges;

import java.util.Iterator;
import java.util.LinkedList;

public class LemonadeChange {
	
	public static void main(String[] args) {
		int[] money = {5,5,10,10,20};
		System.out.println(lemonadeChange(money));
	}
	
	public static boolean lemonadeChange(int[] bills) {
		
		int count_5 = 0;
		int count_10 = 0;
		for(int bill:bills) {
			if(bill==5) {
				count_5+=1;
			}else if( bill==10) {
				if(count_5==0) {
					return false;
				}
				count_5-=1;
				count_10+=1;
			} else if(bill==20) {
				if(count_10>=1 && count_5>1) {
					count_10-=1;
					count_5-=1;
				}else if(count_5 >=3) {
					count_5-=3;
				} else {
					return false;
				}
			} 
		}
		
		return true;
	}

}
