/*
Segment Tree - Segment tree is our binary tree which is used to perform the range 
operation of our array in O(log n) time 
 */
package segmentTree;

public class SegmentTree {
	// Creating a Node class
	class Node{
		int data;
		int startIndex;
		int endIndex;
		Node left;
		Node right;
		
		// Creating a Node Constructor to add the values
		Node(int startIndex , int endIndex){
			this.startIndex = startIndex;
			this.endIndex = endIndex;
		}
	}
	
	// Creating a Root Node for our tree
	Node root;
	
	// Creating a tree Constructor which will call create tree function from our array
	public SegmentTree(int[] arr){
		this.root = constructTree(arr,0,arr.length - 1);
	}
	
	private Node constructTree(int[] arr , int start , int end) {
		// if start and end same then we have reached our leaf node so create a new leaf
		if(start == end) {
			Node leaf = new Node(start,end);
			leaf.data = arr[start]; // array value at that index will be taken in data
			return leaf;
		}
		
		// Create new Node for values from start to our End
		Node node = new Node(start,end);
		
		// Taking our mid for our array so we can divide our array into half for Tree
		int mid = start + (end - start)/2;
		
		// Taking Recursion to divide our array further until leaf node
		node.left = this.constructTree(arr, start, mid); // first Half
		node.right = this.constructTree(arr, mid + 1, end); // Second Half
		
		node.data = node.left.data + node.right.data;
		
		return node;
	}
	
	// Display Function for Segment Tree
	public void display() {
		display(this.root);
	}
	
	private void display(Node node) {
		// If Node not Found in the index return null as not found
		if(node == null) {
			return;
		}
		
		// variable string to store our value or to put data
		String str = "";
		
		// Displaying Left Node First
		if(node.left != null) {
			str = str + "[" + node.left.startIndex + "-" + node.left.endIndex + "] data = "+ node.left.data +" => ";
		}else {
			str = str + "There is No Left child";
		}
		
		// Displaying Our Current Node 
		str = str + "[" + node.startIndex + "-" + node.endIndex + "] data = " + node.data;
		
		// Displaying Our Right Node at last
		if(node.right != null) {
			str = str + " <= [" + node.right.startIndex + "-" + node.right.endIndex + "] data = " + node.right.data;
		}else {
			str = str +  "There is No Right Index";
		}
		
		System.out.println(str);
		
		// Calling the Recursion Function for our left and Right Node Respectively
		if(node.left != null) {
			display(node.left);			
		}
		if(node.right != null) {
			display(node.right);			
		}
	}
	
	
	// Creating Our Query Function to calculate our Data from the specific Range of index
	public int query(int qsi , int qei) {
		// qsi = Query Start Index
		// qei = Query End Index
		return this.query(this.root, qsi , qei);
	}
	
	private int query(Node node , int qsi , int qei) {
		if(node.startIndex >= qsi && node.endIndex <= qei) {
			// Our both inside completely inside the query index so return full value
			return node.data;
		}
		else if(node.startIndex > qei || node.endIndex < qsi) {
			// our node index not inside query then completely ignore the value and return 0 
			return 0;
		}
		else {
			// if our data is overlapping then return call recursion on left and right index
			return this.query(node.left,qsi,qei) + this.query(node.right,qsi,qei);
		}
	}
	
	// Update the value on our node in O(log n) time 
	public void update(int index , int value) {
		this.root.data = update(this.root,index,value);
	}
	
	private int update(Node node , int value , int index) {
		// First find if node in range or node found update it's value
		if(node.startIndex <= index && node.endIndex >= index) {
			// Index found so update it's value
			node.data = value;
			return node.data;
		}else {
			// Update all the Parent if child value is changed 
			int leftAns = update(node.left ,index,value);
			int rightAns = update(node.left,index,value);
			
			node.data = leftAns + rightAns;
			return node.data;
		}
	}
}
