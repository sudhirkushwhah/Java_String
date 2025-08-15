package com.order.string.java;

public class Palindrome_string {
	public static void main(String[] args) {
		String str = "Maurya";
		String str2 = "madam";
		
		//check the string is PALINDROME
		boolean isPalindrome = str.equals(new StringBuilder(str).reverse().toString());
		
		//print the output
		System.out.println(isPalindrome);
		
		System.out.println("----------");
		//check 
		boolean isPalindrome2 = str2.equals(new StringBuilder(str2).reverse().toString());
		
	    System.out.println(isPalindrome2);
		
		 
		
		
	}

}
