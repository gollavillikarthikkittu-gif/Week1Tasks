package classes;

public class Debug {

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		
	}
	static void method1() {
		method2();
		System.out.println("Hello method 1");
	}
	static void method2() {
		Debug m = new Debug();
		m.method3();
		System.out.println("Hello method 2");
	}
	void method3() {
		method4();
		System.out.println("Hello method 3");
		 
	}
	static void method4() {
		method5();
		System.out.println("Hello method 4");
	}
	static void method5() {
		System.out.println("Hello method5");
	}
}
