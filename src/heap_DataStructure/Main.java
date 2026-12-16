package heap_DataStructure;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) throws Exception {
		Heap<Integer> heap = new Heap<>();
		heap.insert(30);
		heap.insert(10);
		heap.insert(50);
		heap.insert(90);
		heap.insert(20);
		heap.insert(70);
		heap.insert(100);
		heap.insert(80);
		
		System.out.println(heap.remove());
		
		ArrayList<Integer> sorted = heap.heapSort();
		
		System.out.println(sorted);
	}
}
