package heap_DataStructure;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {
	// Creating one list to store our data of our heap
	private ArrayList<T> list;
	
	// Constructor to Initialize our List
	Heap(){
		list = new ArrayList<T>();
	}
	
	// Swap Function to Swap the Elements in Our List
	public void swap(int first , int second) {
		T temp = list.get(first);
		list.set(first, list.get(second));
		list.set(second, temp);
	}
	
	// Creating Function to Get our desired index as tree
	// 1. Parent index
	private int parent(int index) {
		return (index - 1)/2; // returns parent index of certain element 
	}
	
	// 2. Left child
	private int left(int index) {
		return (index * 2) + 1;
	}
	
	// 3. Right Child
	private int right(int index) {
		return (index * 2) + 2;
	}
	
	// INSERTION IN THE HEAP TREE OR HEAP DATA STRUCTURE
	public void insert(T value) {
		// Condition - all elements below parent of tree should be less than the parent
		list.add(value);
		uphill(list.size() - 1); // Move from late element to top one by one to balance our tree
	}
	
	private void uphill(int index) {
		// Base Condition
		if(index == 0) {
			// means at top of tree so return
			return;
		}
		
		int p = parent(index); // Index of parent Element
		
		// if child > parent
		if(list.get(index).compareTo(list.get(p)) < 0) {
			swap(index,p);
			uphill(p);
		}
	}
	
	// REMOVING FROM OUR TREE
	public T remove() throws Exception {
		if(list.isEmpty()) {
			throw new Exception("Removing From Empty Heap");
		}
		
		T temp = list.get(0); // Top Element of Heap
		
		T last = list.remove(list.size() - 1); // last Element
		
		if(!list.isEmpty()) {
			// Add last Element to the Front
			list.set(0, last);
			downhill(0);
		}
		
		return temp;
	}
	
	private void downhill(int index) {
		int min = index;
		int left = left(index);
		int right = right(index);
		
		// if left < min
		if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0 ) {
			min = left;
		}
		
		// if right < min
		if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0 ) {
			min = right;
		}
		
		// now if min is not same index then perform swapping
		else if(min != index) {
			swap(min,index);
			downhill(min);
		}
	}
	
	// HEAP SORT USING HEAP
	public ArrayList<T> heapSort() throws Exception{
		ArrayList<T> data = new ArrayList<>();
		
		while(!list.isEmpty()) {
			data.add(this.remove());
		}
		
		return data;
	}
} 
