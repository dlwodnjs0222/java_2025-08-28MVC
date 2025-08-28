package test1;

import java.util.HashMap;
import java.util.Map;

class Mercenary{
	String name;
	String country;
	
	public Mercenary(String name, String country) {
		super();
		this.name = name;
		this.country = country;
	}
	
}

public class HashmapEX {

	public static void main(String[] args) {
		Map<String, Mercenary> map = new HashMap<>();
		map.put("1", new Mercenary("Scout / Jeremy Willis ", "U.S.A, Massachusetts Boston"));
		map.put("2", new Mercenary("Solider / Jane Doe", "U.S.A, Midwast"));
		map.put("3", new Mercenary("Pyro / Unknown", "Unknown"));
		
		map.put("4", new Mercenary("Demoman / Tavish Finnegan DeGroot", "Scottish, Highlands Ullapool"));
		map.put("5", new Mercenary("Heavy / Mikhail", "Russia, East Siberian Mountains Dzhugdzhur(Джугджу́р)"));
		map.put("6", new Mercenary("Enginner / Dell Conagher", "U.S.A, Texas, Bee cave"));
		
		map.put("7", new Mercenary("Medic / Herbert Ludeig", "Germany, Baden-Württemberg, Stuttgart"));
		map.put("8", new Mercenary("Sniper / Mick Mnudy", "New Zealand(born), Australia(raised) "));
		map.put("9", new Mercenary("Spy / Unknown", "France, Paris"));
				
		System.out.println(map.get("8").name);
		System.out.println(map.get("8").country);
	}

}
