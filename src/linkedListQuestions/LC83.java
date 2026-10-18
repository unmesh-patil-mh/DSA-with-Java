/*
 83. Remove Duplicates from Sorted List :-
Given the head of a sorted linked list, delete all duplicates such that each element
appears only once. Return the linked list sorted as well. 
 */

package linkedListQuestions;



public class LC83 {
	
	public class ListNode {
		      int val;
		      ListNode next;
		      ListNode() {}
		      ListNode(int val) { this.val = val; }
		      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
		 }
		 
	
	// Code 
	public ListNode deleteDuplicates(ListNode head) {
		ListNode node = head;
		
		// TILL OUR LINKED LIST NOT END TILL LAST
		while(node.next != null) {
			if(node.val == node.next.val) {
				// Skip this to next
				node.next = node.next.next;
				
			}else {
				node = node.next; // If no duplicate move to next Node
			}
		}
		return head;
	}
}
