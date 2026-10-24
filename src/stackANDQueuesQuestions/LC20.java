/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', 
determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.*/

package stackANDQueuesQuestions;

import java.util.Stack;

public class LC20 {
	public boolean isValid(String s) {
		
		Stack<Character> stack = new Stack<>();
		
		for(char ch : s.toCharArray()) {
			if(ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			}else {
				
				// if empty return false 
				if(stack.isEmpty()) {
					return false;
				}
				
				// check and pop Elements one by one
				if(ch == ')' && stack.peek() == '(') {
					stack.pop();
				}
				else if(ch == '}' && stack.peek() == '{') {
					stack.pop();
				}
				else if(ch == ']' && stack.peek() == '[') {
					stack.pop();
				}
			}
		}
		
		return stack.isEmpty();
	}
}
