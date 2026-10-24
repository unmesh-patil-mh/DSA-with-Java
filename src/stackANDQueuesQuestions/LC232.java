/*
232. Implement Queue using Stacks

Implement a first in first out (FIFO) queue using only two stacks. The implemented queue 
should support all the functions of a normal queue (push, peek, pop, and empty).

Implement the MyQueue class:

void push(int x) Pushes element x to the back of the queue.
int pop() Removes the element from the front of the queue and returns it.
int peek() Returns the element at the front of the queue.
boolean empty() Returns true if the queue is empty, false otherwise.
Notes:

You must use only standard operations of a stack, which means only push to top, peek/pop 
from top, size, and is empty operations are valid.
Depending on your language, the stack may not be supported natively. You may simulate a 
stack using a list or deque (double-ended queue) as long as you use only a stack's 
standard operations.
  
 */

package stackANDQueuesQuestions;

import java.util.Stack;

public class LC232 {
	
	// Push EFFECTIVE Solution
	
	private Stack<Integer> first;
	private Stack<Integer> Second;
	
    public LC232() {
        first = new Stack<>();
        Second = new Stack<>();
    }
    
    public void push(int x) {
        first.push(x);
    }
    
    public int pop() {
        if(first.isEmpty()) {
        	return -1;
        }
        
        // Copying first Element Array into Second as in reverse order
        while(!first.isEmpty()) {
        	Second.push(first.pop());
        }
        
        int removed =  Second.pop();
        
        // Returning All Elements back to first
        while(!Second.isEmpty()) {
        	first.push(Second.pop());
        }
        
        return removed;
    }
    
    public int peek() {
    	while(!first.isEmpty()) {
    		Second.push(first.pop());
    	}
    	
    	int peeked = Second.peek();
    	
    	while(!Second.isEmpty()) {
    		first.push(Second.pop());
    	}
    	
    	return peeked;
    }
    
    public boolean empty() {
        if(first.isEmpty()) {
        	return true;
        }
        
        return false;
    }
    
    // Pop EFFECTIVE Solution
    public void push1(int x) {
        while(!first.isEmpty()) {
        	Second.push(first.pop());
        }
        
        // adding on top of Second
        Second.push(x);
        
        while(!Second.isEmpty()){
        	first.push(Second.pop());
        }
    }
    
    public int pop1() {
        return first.pop();
    }
    
    public int peek1() {
    	return first.peek();
    }
    
    public boolean empty1() {
        if(first.isEmpty()) {
        	return true;
        }
        return false;
    }
}
