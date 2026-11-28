package com.multilevelnheritance;

public class Puppy extends Dog {

	String name="Charo";
	double weight = 10;
	
	public void play()
	{
		System.out.println("Method of Puppy.Puppy Playing with Ball");
		System.out.println("Puppy:"+name);
	}
	
	public static void main(String[] args) {
		Puppy p = new Puppy();
		p.eat();
		p.bark();
		p.play();
		System.out.println("Dog Food is:"+p.food);
		System.out.println("Dog age is:"+p.age);
	}
}
