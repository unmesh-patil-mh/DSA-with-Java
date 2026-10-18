/*
202. Happy Number :-
Write an algorithm to determine if a number n is happy.

A happy number is a number defined by the following process:

Starting with any positive integer, replace the number by the sum of the squares of its 
digits.
Repeat the process until the number equals 1 (where it will stay), or it loops endlessly 
in a cycle which does not include 1.
Those numbers for which this process ends in 1 are happy.
Return true if n is a happy number, and false if not.

 

Example 1:

Input: n = 19
Output: true
Explanation:
12 + 92 = 82
82 + 22 = 68
62 + 82 = 100
12 + 02 + 02 = 1
Example 2:

Input: n = 2
Output: false 
 */

package linkedListQuestions;

public class LC202 {
	// WE WILL USE FAST AND SLOW POINTER
	
	// 1. Square Sum Function
	public int squaresum(int n) {
		int ans = 0;
		
		while(n > 0) {
			int rem = n % 10;
			ans += rem * rem;
			n /= 10;
		}
		
		return ans;
	}
	
	// 2. Happy Number :-
	public boolean isHappy(int n) {
		int slow = n;
		int fast = n;
		
		do {
			slow = squaresum(slow); // first square
			fast = squaresum(squaresum(fast)); // skip middle square and move forward			
		}while(slow != fast);
		
		if(slow == 1) {
			return true;
		}
		
		return false;
	}
}
