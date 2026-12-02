package com.arrayusingforandforeachdecalreinitialization;

public class ArrayForAndForEachLoop {

	public static void main(String[] args) {
		
		String [] arrayOfString = {"ABC","DEF","IJK","LMN","OPQ","RST","UVW","XYZ"};
		System.out.println("-----Using For Loop String Display------");
		
		for(int i = 0; i < arrayOfString.length;i++)
		{
			System.out.println(arrayOfString[i]);
		}
		
		System.out.println("-----Using For Each Loop Char Display------");
		char []  arrayOfChar = {'A','B','C','D'};
		
		for(char c :arrayOfChar)
		{
			System.out.println(c);
		}
		
		System.out.println("-----Using For Loop Int (Numbers) Display------");
		
		int [] arrayOfInt = {11,12,13,14,15,16};
		
		for(int i = 0; i <arrayOfInt.length;i++)
		{
			System.out.println(arrayOfInt[i]);
		}
	}
}
