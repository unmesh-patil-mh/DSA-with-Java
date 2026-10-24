package stackANDqueue;

public class CustomStack {
	
	protected int[] data; // creating a array where we will store Element
	protected static final int DEFAULT_SIZE = 10; // the default size will be 10
	
	int ptr = -1; // pointer variable to iterate through our array used for operation
	
	// Creating Constructor
	public CustomStack() {
		this(DEFAULT_SIZE);
	}
	
	public CustomStack(int size) {
		this.data = new int[size];
	}
	
	// Edge cases checking functions
	public boolean isFull() {
		return ptr == data.length - 1;
	}
	
	public boolean isEmpty() {
		return ptr == -1;
	}
	
	// Addition Function in Stack -> push();
	public boolean push(int item) throws Exception {
		if(isFull()) {
			throw new Exception("Stack is Full");
		}
		
		ptr++;
		data[ptr] = item;
		return true;
	}
	
	// Deletion Method -> pop()
	public int pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Stack is Empty");
		}
		
		int removed = data[ptr];
		
		ptr--;
		
		return removed;
	}
	
	// peek()
	public int peek() throws Exception {
		if(isEmpty()) {
			throw new Exception("Stack is Empty");
		}
		
		return data[ptr];
	}
	
	// Display Function
	public void display() {
		for(int i = ptr ; i >= 0 ; i--) {
			System.out.print(data[i] +  " -> ");
		}
		System.out.print("START");
	}
}
