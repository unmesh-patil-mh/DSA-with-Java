package largeValues;
import java.util.*;
import java.math.BigInteger;

public class BigIntegerInJava {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		// Calling our Big Integer value with help of 3 types 
		BigInteger A = BigInteger.valueOf(20); // Storing value in A directly 
		BigInteger B = new BigInteger("1234"); // Storing String as Value (Generally used)
		BigInteger C = BigInteger.TEN; // Storing Constant as our value
		
		System.out.println(A);
		System.out.println(B);
		System.out.println(C);
		
		// Comparing using the BigInteger Value
		if(A.compareTo(B) < 0) { // Is B Greater than A 
			System.out.println("Yes");
		}
		
		// Operations using our BigInteger Values
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Value: ");
		BigInteger a = new BigInteger(sc.next());
		System.out.println("Enter Second Value: ");
		BigInteger b = new BigInteger(sc.next());
		
		// Operations on our BigInteger values
		BigInteger sum = a.add(b); // Addition
		BigInteger sub = a.subtract(b); // Subtraction
		BigInteger mul = a.multiply(b); // Multiplication
		BigInteger div = a.divide(b); // Division
		// Many More Operations
		
		System.out.println("Addition is: " + sum);
		System.out.println("Substracction is: " + sub);
		System.out.println("Multiplication is: " + mul);
		System.out.println("Division is: " + div);
		
		// Converting our BigInteger into integer
		int i = A.intValue();
		System.out.println(i);
	}
}
