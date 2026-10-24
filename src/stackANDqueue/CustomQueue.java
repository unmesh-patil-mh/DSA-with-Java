package stackANDqueue;

public class CustomQueue {
	private int[] data;
	protected static final int DEFAULT_SIZE = 10;
	
	int ptr = 0 ;
	
	public CustomQueue() {
		this(DEFAULT_SIZE);
	}
	
	public CustomQueue(int size) {
		this.data = new int[size];
	}
	
	public boolean isFull() {
		return ptr == data.length - 1;
	}
	
	public boolean isEmpty() {
		return ptr == 0;
	}
	
	// Adding in the Queue
	public boolean add(int item) throws Exception {
		if(isFull()) {
			throw new Exception("Queue Is Full Cannot Add new Item");
		}
		
		data[ptr++] = item;
		
		return true;
	}
	
	// Removing item in the Queue
	public int remove() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is Empty Cannot remove Item");
		}
		
		int removed = data[0];
		
		// we will move each element forward one by one as our first item is removed
		for(int i = 1 ; i < ptr  ; i++) {
			data[i - 1] = data[i];
		}
		
		ptr--;
		
		return removed;
	}
	
	public int front() throws Exception {
		if(isEmpty()) {
			throw new Exception("Cannot Return First Element of Empty Queue");
		}
		
		return data[0];
	}
	
	// Display Function
	public void display() {
		for(int i = 0 ; i < ptr ; i++) {
			System.out.print(data[i] + " -> " );
		}
		System.out.print("END");
	}
}
