package classes;

public class Runtime {

	public static void main(String[] args) {
		System.out.println("Main method started");
		method1();
		}
	
		static void method1() {
			method2();
			System.out.println("Welcome java 1 :");
		}
		
		static void method2() {
			method3();
			System.out.println("welcome java 2 :");
		
	}
		static void method3() {
			Runtime me = new Runtime();
			me.method4();
			System.out.println("welcome java 3 :");
			
		}
		
		void method4() {
			Runtime me = new Runtime();
			me.method5();
			System.out.println("welcome java 4 :");
		}
		
		void method5() {
			method6();
			System.out.println("welcome java 5 :");
		}
		
		static void method6() {
			Runtime me = new Runtime();
			me.method7();
			System.out.println("welcome java 6 :");
		}
		
		void method7() {
			System.out.println("welcome java 7 :");
		}

}
 