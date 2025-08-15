package com.order.string.java;

public class String_Modification {
	public static void main(String[] args) {
		String string = "    GOOD EVENING ";
		String string2 = "Animal_Lepord";
		String string3 = "MONDAY_FRIDAY";
		
		
		//print as it is 
		System.out.println(string);
		
		//trim the space
		System.out.println(string.trim());
		
		System.out.println("----------------");
		//convert toLowecase
		String str  = string3.toLowerCase();
		System.out.println(str);
		
		System.out.println("-------------------");
		//CONVERT TO UPPER CASE
		String str5 = string2.toUpperCase();
		System.out.println(str5);
		
		System.out.println("-------------------------");
		//REPLACE CHARACTER
		String str6 = string3.replace("M", "S");
		System.out.println(str6);
	}

}
