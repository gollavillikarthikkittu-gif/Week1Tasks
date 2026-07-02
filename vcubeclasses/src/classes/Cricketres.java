package classes;

public class Cricketres {
	String name;
	int testruns;
	int jerseyno;	
	
	static String countryname = "South Africa";
	

	public static void main(String[] args) {
		System.out.println("Player info 1 :");
		Cricketres cr1 = new Cricketres();
		cr1.name = "ABD de villiers";
		cr1.testruns = 8674;
		cr1.jerseyno = 17;
		System.out.println("countryname : " + countryname);
        System.out.println("name : " +cr1.name );
        System.out.println("testruns :" + cr1.testruns);
        System.out.println("jerseyno :" + cr1.jerseyno);
        
        Cricketres cr2 = new Cricketres();
		cr2.name = "FAF du plesis";
		cr2.testruns = 7084;
		cr2.jerseyno = 18;
		System.out.println("countryname : " + countryname);
        System.out.println("name : " +cr2.name );
        System.out.println("testruns :" + cr2.testruns);
        System.out.println("jerseyno :" + cr2.jerseyno);
		
	}

}
