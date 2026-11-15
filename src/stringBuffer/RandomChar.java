package stringBuffer;

import java.util.*;

public class RandomChar {
	public static String randomGenerate(int size) {
		// New String buffer created of our specific size
		StringBuffer sb = new StringBuffer(size);
		
		// taking random function to generate random integer
		Random random = new Random();
		
		for(int i = 0 ; i < size ; i++) {
			// ASCII value of a-z start from 97 and there are 26 letters so our
			// random char should be between 97-123
			char ch = (char) (97 + (int) (random.nextFloat() * 26));
			sb.append(ch);
		}
		
		return sb.toString();
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number of Character in our String: ");
		int size = sc.nextInt();
		
		System.out.println(randomGenerate(size));
	}
}
