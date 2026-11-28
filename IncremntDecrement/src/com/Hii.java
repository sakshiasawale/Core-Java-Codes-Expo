package com;

public class Hii {

	public static void main(String[] args) {
		int a = 1;
		System.out.println(a++);//1  2
		System.out.println(++a);//3
		
		a = (--a )-( a--) + (a++) + (++a);
		// 2-2+1+3=4
		System.out.println(a);
	}
}
