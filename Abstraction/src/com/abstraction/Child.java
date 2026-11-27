package com.abstraction;

public  class Child extends Parent{
	
	
	@Override
	public void m2() {
		System.out.println("===Child class m2 method override====");
		
	}

	@Override
	public void m3() {
		System.out.println("===Child class m3 method override====");
		
	}
	
	public void m4()
	{
		System.out.println("====Child class ");
	}
	
	@Override
	public int m5() {
		
		System.out.println("====Parent Class Override Method ====");
		return 29;
	}
	
	@Override
	public String m6() {
		System.out.println("====Parent class Override method");
		return "Sakshi";
	}
	
	public static void main(String[] args) {
		
		Parent p = new Child();
		p.m1();
		p.m2();
		p.m3();
		int a = p.m5();
		System.out.println(a);
		String s = p.m6();
		System.out.println(s);
		System.out.println();
		
		Child c = new Child();
		c.m1();
		c.m2();
		c.m3();
		c.m4();
		c.m5();
		int a1 = p.m5();
		System.out.println(a1);
		String s1 = c.m6();
		System.out.println(s1);
	}
}
