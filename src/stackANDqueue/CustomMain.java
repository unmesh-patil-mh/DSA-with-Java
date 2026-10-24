package stackANDqueue;

public class CustomMain {
	
	public static void main(String[] args) throws Exception {
		// Initializing our custom stack in code
//		CustomStack stack = new CustomStack(5); 
//		CustomDynamicStack stack = new CustomDynamicStack(5);
//		
//		stack.push(10);
//		stack.push(20);
//		stack.push(30);
//		stack.push(40);
//		stack.push(50);
//		stack.push(60);
//		
//		stack.display();
//		
//		System.out.println();
//		
//		System.out.println(stack.peek());
//		
//		stack.pop();
//		
//		stack.display();
		
		
//		customQueue q = new CustomQueue();
		CustomCircularQueue q = new CustomCircularQueue();
		
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		q.add(50);
		
		q.display();
		
		System.out.println();
		
		q.front();
		
		System.out.println(q.remove());
		
		q.display();
	}
	
}
