package com.reveredstring;

public class ReveredString {

	public static void main(String[] args) {


        String str = "Sauraksha";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                int num = ch - 'A' + 1;
                System.out.print(num + " ");

            }
            else if (ch >= 'a' && ch <= 'z') {

                int num = ch - 'a' + 1;
                System.out.print(num + " ");

            }
        }
    }


}
