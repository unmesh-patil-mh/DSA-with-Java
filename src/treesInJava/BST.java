package treesInJava;

// Binary Search Tree Implementation 
public class BST {
	 
	public BST() {
		
	}
	
	class Node{
		int value;
		int height;
		Node left;
		Node right;
		
		public Node(int value) {
			this.value = value;
		}
		
		public int getvalue() {
			return value;
		}
	}
	
	private Node root;
	
	// Function to get Height of tree
	public int height(Node node) {
		if(node == null) {
			return -1;
		}
		
		return node.height;
	}
	
	// To Check whether the Array is Empty
	public boolean isEmpty() {
		return root == null;
	}
	
	// Insertion in Binary Search Tree
	public void add(int value) {
		root = add(root,value);
	}
	
	private Node add(Node node , int value) {
		if(node == null) {
			Node ans = new Node(value);
			return ans;
		}
		
		// if Value < root insert on left Side of tree
		if(value < node.value) {
			node.left = add(node.left,value);
		}
		
		// if value > root insert on right side of tree
		if(value > node.value) {
			node.right = add(node.right , value);
		}
		
		// Updating the Height of our tree
		node.height = Math.max(height(node.left), height(node.right)) + 1;
		
		return node;
	}
	
	// TO Check Whether our tree is Balanced or Not
	public boolean balanced() {
		return balanced(root);
	}
	
	private boolean balanced(Node node) {
		if(node == null) {
			return true;
		}
		
		return true;
		
		
//		return Math.acos((height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right) );
	}
	
}
