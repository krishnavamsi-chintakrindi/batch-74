package com.javaintroduction;

public class Test2 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalazed");
	}
	//Creating method
	void hello(){
		System.out.println("Finalized");
	}
	void test() {
		Test2 t = new Test2();
		System.out.println(t);
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Test2 c1 = new Test2();
		Test2 c2 = new Test2();
		Test2 c3 = new Test2();
		Test2 c4 = new Test2();
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		c1=null;// Nullyfying
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		c3=c4;// Reassigning
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.gc();
		new Test2().hello();
	}

}
