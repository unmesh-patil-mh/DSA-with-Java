package linkedListQuestions;



public class Reversal {
	private Node tail;
    private Node head;
    private int size;

    public Reversal() {
        this.size = 0;
    }

    private class Node {
        int val;
        Node next;

        Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }
    
	// REVERSING WITH HELP OF RECURSSION
	public void reverse(Node node) {
		if(node == tail) {
			head = tail;
			return;
		}
		
		// Applying recursion
		reverse(node.next);
		
		// Reversing one by one
		tail.next = node;
		tail = node;
		tail.next = null;
	}
	
	
	// IN PLACE REVERSAL OF LINKED LIST (WITHOUT RECURSSION) :-
	public void reverse() {
		// checking edge case
		if(size <= 2) {
			return;
		}
		
		// Initializing values
		Node prev = null;
		Node present = head;
		Node next = present.next;
		
		while(present != null) {
			present.next = prev; // reversing
			
			// incrementing values
			prev.next = present;
			present.next = next;
			if(next != null) {
				next = next.next;
			}
			head = prev;
		}
	}
}
