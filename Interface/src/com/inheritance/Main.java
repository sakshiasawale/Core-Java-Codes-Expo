package com.inheritance;

public class Main implements M3 {

	@Override
	public void m2() {
		System.out.println("---M2 Method---");
		
	}

	@Override
	public void m1() {
		System.out.println("---M1 Method---");
		
	}

	@Override
	public void m3() {
		System.out.println("---M3 Method---");
		
	}
	
	public void m4()
	{
		System.out.println("---M4 Method---");
	}

	public static void main(String[] args) {
		M1 m = new Main();
		System.out.println(M1.x);
		m.m1();
		
		M2 m2 = new Main();
		System.out.println(M2.y);
		m2.m2();
		m2.m1();
		
		M3 m3 = new Main();
		System.out.println(M3.z);
		m3.m1();
		m3.m2();
		m3.m3();
		
		Main main = new Main();
		main.m1();
		main.m2();
		main.m3();
		main.m4();
	}
}
