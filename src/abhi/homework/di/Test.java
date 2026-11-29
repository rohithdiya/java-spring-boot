package abhi.homework.di;

public class Test {
	
	public static void main(String[] arags) {
		
		// DI using constructor
		Transport t1 = new Transport(new Air());
		t1.journey();
		
		// DI using field level injection
		Transport t2 = new Transport();
		t2.transportBy = new Water();
		t2.journey();
		
		// DI using setter method injection
		Transport t3 = new Transport();
		t3.setTransport(new Road());
		t3.journey();
		
	}

}
