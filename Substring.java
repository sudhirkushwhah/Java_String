package com.order.string.java;

public class Substring {
	public static void main(String[] args) {
		String string = "Animal_Elephant";
		
		//print string 
		System.out.println(string);
		
		//sub sequence of the string 
		CharSequence s1 = string.subSequence(2,6);
		System.out.println(s1);
		
		//string print substring 
		
		String s2 = string.substring(5);
		System.out.println(s2);
		
		String s4 = string.substring(4,8);
		System.out.println(s4);
		
	}

}
