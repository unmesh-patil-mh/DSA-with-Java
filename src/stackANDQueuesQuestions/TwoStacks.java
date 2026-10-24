/*
https://www.hackerrank.com/challenges/game-of-two-stacks/problem
*/

package stackANDQueuesQuestions;

import java.util.Arrays;

public class TwoStacks {
	static int twoStacks(int x , int[] a , int[] b) {
		if(twoStack(x,a,b,0,0) == 0) {
			return 0;
		}
		return twoStack(x,a,b,0,0) - 1;
	}
	
	private static int twoStack(int x , int[] a , int[] b , int sum , int count) {
		if(sum > x) {
			return count;
		}
		
		if(a.length == 0 && b.length == 0) {
			return count;
		}
		
		// USING RECURION WE WILL TRY TO TAKE MAX SUM OF BOTH STACK
		int sum1 = twoStack(x , Arrays.copyOfRange(a, 1, a.length) , b , sum + a[0] , count + 1);
		
		int sum2 = twoStack(x, a , Arrays.copyOfRange(b, 1, b.length) , sum + b[0] , count + 1);
		
		// Now Return MAX COUNT From both and use it
		return Math.max(sum1, sum2);
	}
}
