package com.Shravani;

public class Task6 {

	public static void main(String[] args) {
		int[] arr = {90,87,94,12,45,67,76};
		int max = 0;
		
		for(int i = 1;i < arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}	
		}
		System.out.println("largest number"+" "+max);
	}

}
