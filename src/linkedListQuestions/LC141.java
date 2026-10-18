/*
141. Linked List Cycle

Given head, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached
again by continuously following the next pointer. Internally, pos is used to denote the 
index of the node that tail's next pointer is connected to. Note that pos is not passed 
as a parameter.

Return true if there is a cycle in the linked list. Otherwise, return false. 
 */


package linkedListQuestions;

public class LC141 {
	
	class ListNode {
		      int val;
		      ListNode next;
		      ListNode(int x) {
		          val = x;
		          next = null;
		      }
	}
	
    public boolean hasCycle(ListNode head) {
    	// FAST AND SLOW POINTER IN LINKED LIST
        ListNode fast = head;
        ListNode slow = head;
        
        // TILL WE DIDN'T GET TO LAST
        while(fast != null && fast.next != null) {
        	fast = fast.next.next; // moving two steps at a time
        	slow = slow.next; // moving one step at a time
        	
        	
        	// IF FAST AND SLOW MEET MEANS THE LINKED LIST IS CYCLIC
        	if(fast == slow) {
        		return true;
        	}
        }
        
        return false;
    }
    
    
    // IF WE WANT TO FIND LENGHT OF CYCLE THEN SAME CODE JUST MOVE SLOW POINTER UNTIL IT
    // IT REACH FAST AGAIN
    public int cycleLength(ListNode head) {
    	ListNode fast = head;
    	ListNode slow = head;
    	
    	while(fast != null && fast.next != null) {
    		fast = fast.next.next;
    		slow = slow.next;
    		
    		if(fast == slow) {
    			ListNode temp = slow;
    			int length = 0;
    			do {
    				temp = temp.next;
    				length++;
    			}while(fast != slow);
    			
    			return length;
    		}
    	}
    	return -1;
    }
}
