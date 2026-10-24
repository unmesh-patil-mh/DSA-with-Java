package stackANDqueue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class InbuitStackQueue {
	
	public static void main(String[] args) {
		
		// 1. STACK -> LIFO (Last in First Out)
		System.out.println("*************STACK*************** ");
		// WE HAVE INTIATED INBUIT STACK FUNCTION OF INTEGER TYPE :- 
		Stack<Integer> stack = new Stack<>();
		
		// Addition -> push() : add item at last of stack
		stack.push(10); // first element
		stack.push(20);
		stack.push(30);
		stack.push(40); // Last element
		
		System.out.println(stack);
		
		// peek() -> Shows Topmost Element of stack
		stack.peek();
		
		// Deletion -> pop() : Removes topmost Element from stack
		System.out.println(stack.pop());
		
		System.out.println(stack);
		
		
		System.out.println();
		System.out.println();
		
		// 2. QUEUE -> FIFO(First In First Out)
		System.out.println("***************QUEUE****************");
		// WE HAVE INTIATED INBUILT QUEUE WE INTITATE QUEUE WITH HELP OF LINKED LIST
		Queue<Integer> queue = new LinkedList<>();
		
		// Addition -> add() : add element at the end of queue 
		queue.add(10); // first element
		queue.add(20);
		queue.add(30);
		queue.add(40); // last element
		
		System.out.println(queue);
		
		// peek() -> shows First element of queue
		System.out.println(queue.peek());
		
		// Deletion -> remove() : Removes First element of queue
		queue.remove();
		
		System.out.println(queue);
		
		
		System.out.println();
		System.out.println();
		
		// 3. DEQUEUE -> ADDITION AND DELETION FROM BOTH ENDS
		System.out.println("***********DEQUEUE************");
		// INTITATING DEQUE WITH LINKED LIST
		Deque<Integer> dq = new LinkedList<>();
		
		// ADDITION
		dq.addFirst(10); // add element at start
		dq.addLast(50); // add element at last
		dq.add(30); // add element at last
		dq.addFirst(40);
		
		System.out.println(dq);
		
		// DELETION 
		dq.removeFirst(); // remove element from start
		dq.removeLast(); // removes element from last
		
		System.out.println(dq);
		
 	}
	
	
}
