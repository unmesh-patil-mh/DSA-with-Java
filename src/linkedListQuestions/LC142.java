/*
142. Linked List Cycle II

Given the head of a linked list, return the node where the cycle begins. 
If there is no cycle, return null.

There is a cycle in a linked list if there is some node in the list that can be reached 
again by continuously following the next pointer. Internally, pos is used to denote the 
index of the node that tail's next pointer is connected to (0-indexed). It is -1 if there
is no cycle. Note that pos is not passed as a parameter.

Do not modify the linked list. 
 */

package linkedListQuestions;

public class LC142 {

	class ListNode {
		      int val;
		      ListNode next;
		      ListNode(int x) {
		          val = x;
		          next = null;
		      }
	}
	public int lengthCycle(ListNode head) {
	    ListNode fast = head;
	    ListNode slow = head;

	    while (fast != null && fast.next != null) {
	        fast = fast.next.next;
	        slow = slow.next;

	        if (fast == slow) {
	            ListNode temp = slow;
	            int length = 0;

	            do {
	                temp = temp.next;
	                length++;
	            } while (temp != slow);

	            return length;
	        }
	    }

	    return 0;
	}

	public ListNode detectCycle(ListNode head) {
	    int length = 0;
	    ListNode fast = head;
	    ListNode slow = head;

	    // Step 1: Detect the cycle
	    while (fast != null && fast.next != null) {
	        fast = fast.next.next;
	        slow = slow.next;

	        if (fast == slow) {
	            length = lengthCycle(slow);
	            break;
	        }
	    }

	    // Step 2: No cycle found
	    if (length == 0) {
	        return null;
	    }

	    // Step 3: Move end ahead by cycle length
	    ListNode start = head;
	    ListNode end = head;

	    while (length > 0) {
	        end = end.next;
	        length--;
	    }

	    // Step 4: Find the cycle starting node
	    while (start != end) {
	        start = start.next;
	        end = end.next;
	    }

	    return start;
	}
}
