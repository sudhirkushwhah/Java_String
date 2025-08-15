package com.order.string.java;

public class Checking_String_content {
	public static void main(String[] args) {
		String string = "Monday_Friday_Tuesday";
		
		//check Monday is available
		boolean str = string.contains("Friday");
		System.out.println(str);
		
		System.out.println("---------------");
		
		//check start with desire sentence
		boolean str2 = string.startsWith("Monday");
		System.out.println(str2);
		
		boolean str3 = string.startsWith("Friday");
		System.out.println(str3);
		
		System.out.println("--------------");
		//check end with
		boolean str4 = string.endsWith("Tuesday");
		System.out.println(str4);
  		
	}

}
