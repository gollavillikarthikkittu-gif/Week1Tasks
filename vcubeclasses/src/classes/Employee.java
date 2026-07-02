package classes;

public class Employee {
	@Override
protected void finalize()  {
		System.out.println("Garbage collector called");
	}

	public static void main(String[] args) {
		System.out.println("Object is eligible for Garbage Collection");
		Employee em1 = new Employee();
		Employee em2 = new Employee();
		Employee em3 = new Employee();
		
		System.out.println(em1);
		System.out.println(em2);
		System.out.println(em3);
		em1 = null;
		em2 = null;
		System.gc();
		System.out.println("------------------------------");
		System.out.println(em1);
		System.out.println(em2);
		System.out.println(em3);
		
	}	
}
