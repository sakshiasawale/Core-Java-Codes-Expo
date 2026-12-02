package com.typecastingnonprimitive;

public class MainClass {

	public P m4()
	{
		P p = new P();
//		return p;
		
		Q q = new Q();
//		return q;
		
		R r = new R();
		return r;
	}
	
	public static void main(String[] args) {
		
		MainClass m = new MainClass();
		P p =m.m4();
		System.out.println(p.i);
		p.m1();
		
	 
		Q q =(Q)m.m4();	
		System.out.println(q.i);
		System.out.println(q.j);
		q.m1();
		q.m2();
		
		R r = (R)m.m4();
		System.out.println(r.i);
		System.out.println(r.j);
		System.out.println(r.k);
		r.m1();
		r.m2();
		r.m3();
	}

}
