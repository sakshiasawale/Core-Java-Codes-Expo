package com.accessmodifier2;

import com.accessmodifer4.Protected;

public class ProtectedModifierExample extends Protected{
	
	public static void main(String[] args) {
		ProtectedModifierExample p = new ProtectedModifierExample();
		System.out.println(p.i);
		System.out.println(p.name);
		p.m1();
	}

}
