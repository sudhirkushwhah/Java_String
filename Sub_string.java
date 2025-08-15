package com.order.string.java;

public class Sub_string {
	public static void main(String[] args) {
		String string = "Today is the Thrusday";
		
		//print the string 
		System.out.println(string);
		
		//filter the desire string
		//sub string start from the index 2
		String s1 = string.substring(2);
		System.out.println(s1);
		
		//start sub indexing from the index 6
		String s3 = string.substring(6);
		System.out.println(s3);
		
		//length of the string 
		System.out.println("length of the string is: "+string.length());
		
	}

}
