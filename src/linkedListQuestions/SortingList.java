package linkedListQuestions;


public class SortingList {
	private Node head;
	private Node tail;
	private int size;
	
	public SortingList() {
		this.size = 0;
		this.head = null;
		this.tail = null;
	}
	
	private class Node{
		private int val;
		private Node next;
		
		public Node(int val) {
			this.val = val;
		}
		
		public Node(int val,Node next) {
			this.val = val;
			this.next = next;
		}
	}
	
	public void addStart(int val) {
		Node node = new Node(val);
		
		node.next = head;
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		
		size++;
	}
	
	public void addLast(int val) {
		if(tail == null) {
			addStart(val);
			return;
		}
		
		Node node = new Node(val);
		tail.next = node;
		tail = node;
		size++;
	}
	
	public void bubbleSort() {
		bubbleSort(size-1 , 0);
	}
	
    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }
    
    private void bubbleSort(int row, int col) {
        if (row == 0) {
            return;
        }

        if (col < row) {
            Node first = get(col);
            Node second = get(col + 1);

            if (first.val > second.val) {
                // swap
                if (first == head) {
                    head = second;
                    first.next = second.next;
                    second.next = first;
                } else if (second == tail) {
                    Node prev = get(col - 1);
                    prev.next = second;
                    tail = first;
                    first.next = null;
                    second.next = tail;
                } else {
                    Node prev = get(col - 1);
                    prev.next = second;
                    first.next = second.next;
                    second.next = first;
                }
            }
            bubbleSort(row, col + 1);
        } else {
            bubbleSort(row - 1, 0);
        }
    }
}
