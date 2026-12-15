package com.jktech.mailapp.controller;

//Write a Java program to display numbers b/w 100-200, 
//whose sum of first and third digit is equal to the middle.

//Ex:- 121,132,143,165,176,...
public class Test2 {
	
	public static void main(String[] args) {
		int first=0,
				second=0,
				three=0;
		
		for (int i = 100; i <=200; i++) {
			
			String no=i+"";
			
			first=Integer.parseInt(no.charAt(0)+"");
			second=Integer.parseInt(no.charAt(1)+"");
			three=Integer.parseInt(no.charAt(2)+"");
			
			if((first+three)==second) {
				
				System.out.print(i+",");//
			}
	
			
		}
		
	}

}
