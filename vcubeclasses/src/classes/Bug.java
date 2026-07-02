package classes;

public class Bug {

	public static void main(String[] args) {
		System.out.println("main methdod started");
		method1();
		
	}
	static void method1 (){
		method2();
		System.out.println("welcome bug1 :");
	}
	static void method2 () {
		Bug me =  new Bug();
		me.method3();
		System.out.println("welcome bug2 :");
	}
	void method3 () {
		method4 ();
		System.out.println("welcome bug3 :");
	}
	static void method4() {
		Bug me = new Bug();
		me.method5(); 
		System.out.println("welcome bug4 :");
	}
	void method5() {
		Bug me = new Bug();
		me.method6(); 
		System.out.println("welcome bug5 :");
	}
	void method6() {
		System.out.println("welcome bug6 :");
	}

}
