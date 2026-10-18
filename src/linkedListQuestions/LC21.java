/*
 21. Merge Two Sorted Lists :-
You are given the heads of two sorted linked lists list1 and list2.

Merge the two lists into one sorted list. The list should be made by splicing together 
the nodes of the first two lists.

Return the head of the merged linked list. 
 */

package linkedListQuestions;

import java.util.LinkedList;


public class LC21 {
	
	
	private Node head;
	private Node tail;
	private int size;
	
	public LC21() {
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
	
	public void addStart(int val) {
		Node node = new Node(val);
		
		node.next = head;
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		
		size++;
	}
	
	
	
	public class ListNode {
		int val;
		ListNode next;
		ListNode() {}
		ListNode(int val) { this.val = val; }
		ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	}
	
	public LinkedList mergeTwoLists(ListNode list1, ListNode list2) {
		
		LinkedList ans = new LinkedList();
		while(list1 != null && list2 != null) {
			if(list1.val < list2.val) {
				ans.addLast(list1.val);
				list1 = list1.next;
			}else {
				ans.addLast(list2.val);
				list2 = list2.next;
			}
		}
		
		// If any One List is finished then second list will continue
		while(list1 != null) {
			ans.addLast(list1.val);
			list1 = list1.next;
		}

		while(list2 != null) {
			ans.addLast(list2.val);
			list2 = list2.next;
		}
		
		return ans;
	}
	
	
	public static void main(String[] args) {
	    LC21 obj = new LC21();

	    // Test Case 1: Both lists contain multiple elements
	    LC21.ListNode list1 = obj.new ListNode(1);
	    list1.next = obj.new ListNode(2);
	    list1.next.next = obj.new ListNode(4);

	    LC21.ListNode list2 = obj.new ListNode(1);
	    list2.next = obj.new ListNode(3);
	    list2.next.next = obj.new ListNode(4);

	    System.out.println("Test Case 1:");
	    System.out.println("List 1: " + listToString(list1));
	    System.out.println("List 2: " + listToString(list2));
	    System.out.println("Merged: " + obj.mergeTwoLists(list1, list2));

	    // Test Case 2: First list is empty
	    LC21.ListNode list3 = null;

	    LC21.ListNode list4 = obj.new ListNode(0);

	    System.out.println("\nTest Case 2:");
	    System.out.println("Merged: " + obj.mergeTwoLists(list3, list4));

	    // Test Case 3: Second list is empty
	    LC21.ListNode list5 = obj.new ListNode(1);
	    list5.next = obj.new ListNode(3);

	    LC21.ListNode list6 = null;

	    System.out.println("\nTest Case 3:");
	    System.out.println("Merged: " + obj.mergeTwoLists(list5, list6));

	    // Test Case 4: Both lists are empty
	    System.out.println("\nTest Case 4:");
	    System.out.println("Merged: " +
	        obj.mergeTwoLists(null, null));

	    // Test Case 5: Lists have different lengths
	    LC21.ListNode list7 = obj.new ListNode(1);
	    list7.next = obj.new ListNode(5);
	    list7.next.next = obj.new ListNode(8);

	    LC21.ListNode list8 = obj.new ListNode(2);
	    list8.next = obj.new ListNode(3);

	    System.out.println("\nTest Case 5:");
	    System.out.println("Merged: " + obj.mergeTwoLists(list7, list8));
	}

	private static String listToString(LC21.ListNode node) {
	    StringBuilder sb = new StringBuilder();

	    while (node != null) {
	        sb.append(node.val).append(" -> ");
	        node = node.next;
	    }

	    sb.append("null");
	    return sb.toString();
	}
}
