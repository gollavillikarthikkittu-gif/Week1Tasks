package classes;

public class Collection {
	@Override
	protected void finalize() {
		System.out.println("garbage was called");
	}

	public static void main(String[] args) {
		System.out.println("object Eligible for garbage");
		Collection co1 = new Collection();
		Collection co2 = new Collection();
		Collection co3 = new Collection();
		 
		System.out.println(co1);
		System.out.println(co2);
		System.out.println(co3);
		co1 = null;
		co2 = null;
		System.gc();
		System.out.println("----------------------------");
		System.out.println(co1);
		System.out.println(co2);
		System.out.println(co3);
		
		
	}

}
