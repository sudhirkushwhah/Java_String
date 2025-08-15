package com.order.string.java;

public class Equal_StringBuilder {
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder();
		sb.append("Number");
		
		StringBuilder sb2 = new StringBuilder();
		sb2.append("Number");
		
		//check == equal method
		boolean string = sb.equals(sb2);
		System.out.println(string);
		
		
		
	}

}
