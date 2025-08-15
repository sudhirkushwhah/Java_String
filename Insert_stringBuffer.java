package com.order.string.java;

public class Insert_stringBuffer {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Kernatak");

		//insert so more string
		sb.insert(8, " is the state of India !");
		
		//print final content after inserting
		System.out.println(sb);
	
	}

}
