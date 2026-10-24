package stackANDqueue;

public class CustomCircularQueue {
	private int[] data;
	private static final int DEFAULT_SIZE = 10;
	
	// INITIALIZING POINTERS
	protected int start = 0;
	protected int end = 0;
	private int size = 0;
	
	public CustomCircularQueue() {
		this(DEFAULT_SIZE);
	}
	
	public CustomCircularQueue(int size) {
		this.data = new int[size];
	}
	
	private boolean isFull() {
		return size == data.length; 
	}
	
	private boolean isEmpty() {
		return size == 0;
	}
	
	// insertion
	public boolean add(int item) throws Exception {
		if(isFull()) {
			throw new Exception("Queue is FULL");
		}
		
		data[end++] = item;
		
		end = end % data.length;
		size++;
		
		return true;
	}
	
	//deletion
	public int remove() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is Empty");
		}
		int removed = data[start++];
		start = start % data.length;
		size--;
		return removed;
	}
	
	public int front() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is Empty");
		}
		
		return data[start];
	}
	
	// display
	public void display() {
		int i = start;
		
		do {
			System.out.print(data[i] + " -> ");
			i++;
			i %= data.length;
		}while(i != end);
		System.out.print("END");
	}
}
