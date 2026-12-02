package com.aniketreversed;

public class AniketReveresed {

	public static void main(String[] args) {

		// 1. Reverse word order
		String str4 = "Hi I am Aniket";

		String[] words = str4.split(" ");

		for (int i = words.length - 1; i >= 0; i--) {

			System.out.print(words[i] + " ");
		}

		System.out.println();

		// 2. Reverse complete characters
		String str = "Hi I am Aniket";

		String reverse = "";

		for (int i1 = str.length() - 1; i1 >= 0; i1--) {

			reverse += str.charAt(i1);
		}

		System.out.println(reverse);
	}
}