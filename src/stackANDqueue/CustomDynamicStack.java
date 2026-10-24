package stackANDqueue;

// Importing all the functions of our Custom Stack
public class CustomDynamicStack extends CustomStack {
	public CustomDynamicStack() {
		super(); // Call CustomStack()
	}
	
	public CustomDynamicStack(int n) {
		super(); // Call CustomStack(int n);
	}
	
	// ALL FUNCTION WILL REMAIN SAME JUST CHANGE OUR PUSH()
	@Override
	public boolean push(int item) throws Exception {
		if(isFull()) {
			// creating new array of twice size of previous array
			int[] temp = new int[data.length * 2];
			
			// adding old arrays element into new array
			for(int i = 0 ; i < data.length ; i++) {
				data[i] = temp[i];
			}
			
			data = temp;
		}
		
		return super.push(item);
	}
}
