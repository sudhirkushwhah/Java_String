
package com.order.string.java;

public class Concat_by_method {
	public static void main(String[] args) {
		String str1 = "Animal "; 
		String str2 = "Crocodile ";
		String str3 = "Lepord ";
		String str4 = "Tiger "; 
		String str5 = "Gorilla ";
		String str6 = "Camel ";
		
		// adding animal one by one
		String concate = str1.concat(str2);
		System.out.println(concate);
		
		String concate2 = concate.concat(str3);
		System.out.println(concate2);
		
		String concate3 = concate2.concat(str4);
		System.out.println(concate3);
		
		String concate4 = concate3.concat(str5);
		System.out.println(concate4);
		
		String concate5 = concate4.concat(str6);
		System.out.println(concate5);
		
		
		
		
	}
	

}
