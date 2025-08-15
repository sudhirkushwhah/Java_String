package com.order.string.java;

public class String_comparison {
	public static void main(String[] args) {
		String string = "Programming";
		String string2 = "Programming";
		String string5 = "java Programming";
		String string3 = "programming";
		
		//equalCase
		boolean str = string.equals(string2);
		System.out.println(str);
		
		System.out.println("-----------------");
		
		//equalIgnoreCase 
		boolean str2 = string.equalsIgnoreCase(string3);
		System.out.println(str2);
		
		System.out.println("---------------");
		boolean str4 = string2.equalsIgnoreCase(string5);
		System.out.println(str4);
		
		
	}

}
