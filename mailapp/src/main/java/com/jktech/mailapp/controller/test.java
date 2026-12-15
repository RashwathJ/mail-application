package com.jktech.mailapp.controller;

import java.util.Arrays;

public class test {
	/*
	 * Write a Java program to display sum of highest 3 numbers in an array
	 * 
	 * int[] arr = {12, 45, 67, 23, 89, 34, 56, 78}
	 */
//	89
//   67
//   78
	
	public static void main(String[] args) {
		
		int[] a = {12, 45, 67, 23, 89, 34, 56, 78};
		
//		int max =arr[0];
		
		
		for (int i = 0; i < a.length; i++) {
			
			for (int j = 0; i < a.length; i++) {
				
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
				
			}
			
		}
		System.out.println(Arrays.toString(a));
		int sum=0;
		for (int i = a.length-1; i>= a.length-4; i--) {
			sum=sum+a[i];
		}
		
		System.out.println("sum of highest 3 numbers in an array :"+sum);
		
	}

}
