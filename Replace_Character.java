package com.order.string.java;

public class Replace_Character {
	public static void main(String[] args) {
		String string = "Reading Book";
		
		System.out.println(string);
		
		// replace the character R to K
		String s1 = string.replace("R","K") ;
		System.out.println(s1);
		
		//replace  the B to T
		String s2 = string.replace("B", "T");
		System.out.println(s2);
	}

}
