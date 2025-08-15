package com.order.string.java;


public class Splitting {
	public static void main(String[] args) {
		String string = "We are from the Gorakhpur and now a days stil in bengaluru";
		
		// split the word 
		String[] strringString = string.split(" ");
		for(String st : strringString) {
			System.out.println(st);
		}
		
	   System.out.println("----------------");
		
	   //split by the character 
		String[] str1 = string.split("|");
		for(String sp : str1) {
			System.out.println(sp);
		}
		
		System.out.println("---------------");
		
		//split by $
		String[] s3 = string.split("$");
		for(String spt : s3) {
			System.out.println(spt);
		}
	}

}
