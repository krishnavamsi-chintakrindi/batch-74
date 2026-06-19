package com.javaintroduction;

public class Test1 {
	static Test1 t= new Test1(); 

	public static void main(String[] args) {
		System.out.println("Main method started");
		t.method1();

	}
	void method1() {
		method2();
		System.out.println("Method 1 Executed");
	}
	void method2() {
		System.out.println("Method 2 Executed");
	}
}
