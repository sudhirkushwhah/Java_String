package com.order.string.java;

public class length_string {

	public static void main(String[] args) {
		System.out.println("");
		String s1 = "january";
		String s2 = "january";
		String s5 = "march";

		String s3 = new String("january");
		String s4 = new String("january");
		String string = "   Samsung, vivo";
		Person p1 = new Person("january");
		Person p2 = new Person("january");

		System.out.println("Length of the string is : " + string.trim().length());

		String noSpaceString = string.replace(',', '7');
		String string2 = noSpaceString.replace(" ", "");

		System.out.println(noSpaceString);
		System.out.println(string2);
		System.out.println(noSpaceString.length());
		System.out.println(string.length());

	}

}

class Person {
	String nameString;

	public Person(String nameString) {
		this.nameString = nameString;
	}

}
