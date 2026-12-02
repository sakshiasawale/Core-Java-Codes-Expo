package com.stringusmethods;

public class StringMethods {

	public static void main(String[] args) {

		System.out.println("----New Keyword-----");
		String s = new String("ABC");
		System.out.println(s);

		System.out.println("-----Literal-----");
		String s1 = "ABC";
		System.out.println(s1);

		System.out.println("------Concat Method------");
		s1 = s1.concat("PQR");
		System.out.println(s1);

		System.out.println("------------------");
		String s2 = "    Hii How Are You??";
		System.out.println(s2);

		System.out.println("-------Trim Method-----");
		s2 = s2.trim();
		System.out.println(s2);

		System.out.println("------Length------");
		System.out.println(s2.length());

		System.out.println("------Upper Case------");
		s2 = s2.toUpperCase();
		System.out.println(s2);

		System.out.println("------Lower Case------");
		s2 = s2.toLowerCase();
		System.out.println(s2);

		System.out.println("--------Char---------");
		char[] c = s2.toCharArray();
		for (char c1 : c) {
			System.out.println(c1);
		}

		System.out.println("------Split------");
		String[] s3 = s2.split(" ");
		for (String string : s3) {
			System.out.println(string);
		}

		System.out.println("------Split based on parts------");
		String[] s4 = s2.split(" ", 3);
		for (String string : s4) {
			System.out.println(string);
		}

		System.out.println("------Start With------");
		boolean s5 = s2.startsWith("hii");
		System.out.println(s5);

		System.out.println("------End With------");
		boolean s6 = s2.endsWith("are");
		System.out.println(s6);

		System.out.println("------Format------");
		String string1 = "Hiii my name is %s , and age is %d";
		string1 = string1.formatted("Sakshi", 22);
		System.out.println(string1);

		System.out.println("------Value of------");
		int x = 10;
		String str = String.valueOf(x);
		System.out.println(str);

		System.out.println("------Join------");
		String join2 = "Hiii";
		String join1 = "Welcome";
		String str6 = String.join("-", join1, join2);
		System.out.println(str6);

		System.out.println("------- Sub String------");
		String str13 = "Hello World";
		String s29 = str13.substring(1, 6);
		System.out.println(s29);

		System.out.println("------- Replace------");
		String str8 = "Hello Java";
		String result = str8.replace("Java", "Python");
		System.out.println(result);
		
		System.out.println("------- Replace All------");
		String str9 = "Java123";
		String result1 = str9.replaceAll("[0-9]", "");
		System.out.println(result1);
		
		System.out.println("--------Empty-------");
		String str5 = "";
		System.out.println(str5.isEmpty());
		
		System.out.println("--------Sub Sequence-------");
		String str4 = "Hello World";
		CharSequence result2 = str4.subSequence(0, 5);
		System.out.println(result2);
	}

}
