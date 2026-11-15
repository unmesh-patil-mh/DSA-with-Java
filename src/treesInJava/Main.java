package treesInJava;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		TreeImplementation tree = new TreeImplementation();
		
		tree.populate(sc);
		
		tree.display();
	}
}
