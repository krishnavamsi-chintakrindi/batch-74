package com.javaintroduction;

public class TestDemo {
	static TestDemo t = new TestDemo();

	public static void main(String[] args) {
		System.out.println("Main method started");
		method1();
	}
		static void method1(){
			t.method4();
			System.out.println("Method 1 Executed");
		}
		
		void method2(){
			method3();
			System.out.println("Method 2 Executed");
		}
		
		static void method3(){
			System.out.println("Method 3 Executed");
		}
		
		void method4() {
			method2();
			System.out.println("Method 4 Executed");
		}
		
}
