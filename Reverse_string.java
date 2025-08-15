package com.order.string.java;

public class Reverse_string {
	public static void main(String[] args) {
		String string = "Sudhir";
		String string2 = "MADAM";
		
	    //reverse the string
		//reverse using stringBuilde 
		String reverse = new StringBuilder(string).reverse().toString();
		System.out.println(reverse);
		
		System.out.println("-------------");
	
		String reverString = new StringBuilder(string2).reverse().toString();
		System.out.println(reverString);
		

	}
}
