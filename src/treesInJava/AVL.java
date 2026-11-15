/*
 AVL Tree is our self balancing binary Search Tree which has all the properties of our
 binary tree but is also self balancing i.e left - right node height difference is 
 between -1 to +1 not greater not less 
 */

package treesInJava;

public class AVL {
	// Constructor of class to call upon empty constructor
	public AVL() {
		
	}
	
	// Creating a class Node to manage our node in the tree
	class Node{
		Node left;
		Node right;
		int value;
		int height;
		
		// Constructor to initialize the node value
		public Node(int value){
			this.value = value;
		}
		
		// Function to get value from our Node
		public int getValue() {
			return value;
		}
	}
	
	
	// Defining our root node as name
	public Node root;
	
	// Function to return the Height of our tree
	static int height(Node node) {
		if(node == null) {
			return -1;
		}
		
		return node.height;
	}
	
	// Checking if our tree is Empty or Full
	public boolean isEmpty() {
		return root == null;
	}
	
	// Displaying Our Tree 
	public void display() {
		// Helper Function for our display Function
		display(root,"");
	}
	private void display(Node node , String details) {
		if(node == null) {
			return;
		}
		
		// Displaying the elements to the left 
		System.out.println(details + node.getValue());
		display(node.left , "Left Childe of " + node.getValue() + " : ");
		display(node.right , "Rigth Child of " + node.getValue() + " : ");
	}
	
	
	// Inserting the Values in our Tree
	public void insert(int value) {
		// Helper Function of insert
		root = insert(value,root);
	}
	private Node insert(int value , Node node) {
		// check conditions and first null is the place our mode will be inserted
		if(node == null) {
			node = new Node(value);
			return node;
		}
		
		// if node value < parent then place node on left 
		if(value < node.value) {
			node.left = insert(value,node.left);
		}
		
		// if node value > parent then place node on right
		if(value > node.value) {
			node.right = insert(value , node.right);
		}
		
		// Update the value after Each insertion of the node
		node.height = Math.max(height(node.left) , height(node.right)) + 1;
		
		
		return rotate(node);
	}
	
	// Rotate function to make tree balance after each insertion
	private Node rotate(Node node) {
		
		// Checking all four conditions of our rotation present 
		
		// Left Heavy Rotation
		if(height(node.left) - height(node.right) > 1) {
			// 	1. LEFT-LEFT ROTATION
			if(height(node.left.left) - height(node.left.right) > 0) {
				// right rotate on the node
				return rightRotate(node);
			}
			// 2. LEFT-RIGHT ROTATION
			if(height(node.left.left) - height(node.left.right) < 0) {
				// fist left rotate on child then right rotate on parent
				node.left = leftRotate(node.left);
				return rightRotate(node);
			}
		}
		
		// Right Heavy Rotation
		if(height(node.left) - height(node.right) < -1) {
			// 3. RIGHT-RIGHT ROATATION
			if(height(node.right.left) - height(node.right.right) < 0) {
				// left rotate the node 
				return leftRotate(node);
			}
			// 3. RIGHT-LEFT ROTATION
			if(height(node.right.left) - height(node.right.right) > 0) {
				// first right rotate child then left rotate parent node
				node.right = rightRotate(node.right);
				node = leftRotate(node);
			}
		}
		
		return node;
	}

	// p -> parent c-> child here
	private Node leftRotate(Node p) {
		Node c = p.right;
		Node t = c.left;
		
		// Rotation
		c.left = p;
		p.right = t;
		
		// update Heights 
		p.height = Math.max(height(p.left) , height(p.right)) + 1;
		c.height = Math.max(height(c.left), height(c.right)) + 1;
		
		return c; // our new root node OR Parent Node
	}

	private Node rightRotate(Node p) {
		Node c = p.left;
		Node t = c.right;
		
		// Rotation
		c.right = p;
		p.left = t;
		
		// Updating Heights
		p.height = Math.max(height(p.left), height(p.right)) + 1;
		c.height = Math.max(height(c.left), height(c.right)) + 1;
		
		return c;
	}
}
