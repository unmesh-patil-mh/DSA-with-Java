/*
 92. Reverse Linked List II :-
Given the head of a singly linked list and two integers left and right where 
left <= right, reverse the nodes of the list from position left to position right, 
and return the reversed list.

Example 1:
Input: head = [1,2,3,4,5], left = 2, right = 4
Output: [1,4,3,2,5] 
*/

package linkedListQuestions;

public class LC92 {
	public class ListNode {
	      int val;
	      ListNode next;
	      ListNode() {}
	      ListNode(int val) { this.val = val; }
	      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	}
	
	class Solution {
	    public ListNode reverseBetween(ListNode head, int left, int right) {
	        if (left == right) {
	            return head;
	        }

	        ListNode current = head;
	        ListNode prev = null;

	        // Move to the node before left
	        for (int i = 0; current != null && i < left - 1; i++) {
	            prev = current;
	            current = current.next;
	        }

	        ListNode last = prev;
	        ListNode newEnd = current;

	        // Reverse the sublist
	        for (int i = 0; i < right - left + 1; i++) {
	            ListNode next = current.next;
	            current.next = prev;
	            prev = current;
	            current = next;
	        }

	        // Connect the reversed sublist
	        if (last != null) {
	            last.next = prev;
	        } else {
	            head = prev;
	        }

	        newEnd.next = current;

	        return head;
	    }
	}
}
