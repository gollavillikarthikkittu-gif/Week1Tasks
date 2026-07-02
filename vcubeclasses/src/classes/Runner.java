package classes;

public class Runner {
	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
	}
	static void method1() {
		Runner me = new Runner();
		me.method2();
		System.out.println("Welcome method1");
	}
	void method2() {
		method3();
		System.out.println("Welcome method2");
	}
	static void method3() {
		method4();
		System.out.println("welcome method3");
	}
	static void method4() {
		System.out.println("welcome method4");
	}
}
