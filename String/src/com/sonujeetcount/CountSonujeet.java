package com.sonujeetcount;

public class CountSonujeet {

	public static void main(String[] args) {

		String str4 = "SONUSONUJEETSONUJEETSONUJEETSONUJEETSONU";

		int sonuCount = 0;
		int sonuJeetCount = 0;

		int i = 0;

		while (i < str4.length()) {

			// First check SONUJEET
			if (str4.startsWith("SONUJEET", i)) {

				sonuJeetCount++;

				// SONUJEET = 8 characters
				i = i + 8;

			}

			// Then check SONU
			else if (str4.startsWith("SONU", i)) {

				sonuCount++;

				// SONU = 4 characters
				i = i + 4;

			}

			else {

				i++;
			}
		}

		System.out.println("SONU Count = " + sonuCount);
		System.out.println("SONUJEET Count = " + sonuJeetCount);
	}
}