package treesInJava;

import java.util.Scanner;

public class TreeImplementation {
	
	public TreeImplementation() {
		
	}
	
	public class Node{
		int value;
		Node left;
		Node right;
		
		// Constructor
		public Node(int value) {
			this.value = value;
		}
	}
	
	private Node root;
	
	// Insertion in Tree 
	public void populate(Scanner sc) {
		System.out.println("Enter the Root Node : ");
		int val = sc.nextInt();
		root = new Node(val);
		
		// calling our helper function
		populate(sc,root);
	}
	
	private void populate(Scanner sc , Node node) {
		System.out.println("Do You want to insert new Node to left : (True/False)" + node.value);
		boolean left = sc.nextBoolean();
		
		if(left) {
			System.out.println("Enter The Value of Left Node : " + node.value);
			int val =  sc.nextInt();
			node.left = new Node(val);
			
			// calling our populate function for left node
			populate(sc,node.left);
		}
		
		System.out.println("Do you want to insert ne Node to Right : (True/False)" + node.value);
		boolean right = sc.nextBoolean();
		
		if(right) {
			System.out.println("Enter The value of Right Node : " + node.value);
			int val = sc.nextInt();
			node.right = new Node(val);
			
			// calling our populate function for right node
			populate(sc,node.right);
		}
	}
	
	// Display Function of our Tree
	public void display() {
		display(root,0);
	}
	
	private void display(Node node , int level) {
		if(node == null) {
			return;
		}
		
		// Display all the elements on the Right
		display(node.right , level + 1);
		
		if(level != 0) { // Not present in the root of our tree
			for(int i = 0 ; i < level - 1 ; i++) {
				System.out.print("\t\t");
			}
			System.out.println("|----->" + node.value);
		}else {
			System.out.print(node.value);
		}
		
		
		// Display all the Elements on Right
		display(node.left , level + 1);
	}
}
