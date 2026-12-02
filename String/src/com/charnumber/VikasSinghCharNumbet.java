package com.charnumber;

public class VikasSinghCharNumbet {

	public static void main(String[] args) {

		String str1 = "vikassingh";

		String values = "";

		for (int i = 0; i < str1.length(); i++) {

			char ch = Character.toLowerCase(str1.charAt(i));

			int num = ch - 'a' + 1;

			values = values + num + " ";
		}

		System.out.println(values.trim());
	}
}
