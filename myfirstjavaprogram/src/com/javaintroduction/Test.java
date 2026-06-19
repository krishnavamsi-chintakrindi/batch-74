package com.javaintroduction;

public class Test {
	public static void method1() {
	
		System.out.println("Method 1 executed");
		method2();
	}
	public static void method2() {
		
		System.out.println("Method 2 executed");
		method3();
	}
	public static void method3() {
		Test t = new Test();
		
		System.out.println("Method 3 executed");
		t.method4();
	}
	void method4() {
		
		System.out.println("Method 4 executed");
		method5();
	}
	void method5() {
		System.out.println("Method 5 executed");
	}

	public static void main(String[] args) {
		method1();
	}

}
