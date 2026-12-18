package hashesInJava;

public class Main {
	public static void main(String[] args) {
		SimpleImplementation s = new SimpleImplementation();
		s.put("Unmesh", "Nashik");
		s.put("Aayush", "Pune");
		s.put("Chini", "Mumbai");
		
		System.out.println(s.get("Unmesh"));
		s.remove("Chini");
	}
}
