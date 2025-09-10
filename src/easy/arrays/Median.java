package easy.arrays;

import java.util.Arrays;

public class Median {

	public static void main(String[] args) {
		int[] nums1 = {1,3};
		int[] nums2 = {2};
		System.out.println(findMedianSortedArrays(nums1,nums2));
	}

	private static double findMedianSortedArrays(int[] nums1, int[] nums2) {
		double median =0.0;
		int m=nums1.length;
		int n = nums2.length;
		int size = m+n;
		int[] mergedArray = new int[size];
		int k=0;
		
		for(int i=0;i<m;i++) {
			mergedArray[k++] = nums1[i];
		}
		for(int i=0;i<n;i++) {
			mergedArray[k++]= nums2[i];
		}
		
		Arrays.sort(mergedArray);
		if((m+n)%2==1) {
			median = (double)mergedArray[(m+n)/2];
		}
		if((m+n)%2 == 0) {
			median = (double)(mergedArray[(m+n)/2]+mergedArray[((m+n)/2)-1])/2;
		}
		return median;
		
	}


	

}
