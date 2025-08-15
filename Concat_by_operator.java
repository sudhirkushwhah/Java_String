package com.order.string.java;

public class Concat_by_operator {

	public static void main(String[] args) {
		String string = "today is monday ";
		String string2 = "first day in a week";
		String string3 = "second week from the four in month";
		
		//CONCATE THE STRING AND STRING2
		String concating = string + string2;
		System.out.println(concating);
		 
		System.out.println("----------");

		String concating2 = concating + string3;
		System.out.println(concating2);
	}

}
