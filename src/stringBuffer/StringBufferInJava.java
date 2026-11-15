/*
 String Buffer is the mutable class of string which is used to store the sequence of the
 Character values. It is thread safe while string builder is not thread safe 
 DEFAULT CAPACITY = 30;
 */
package stringBuffer;

import java.text.DecimalFormat;
import java.util.Arrays;

public class StringBufferInJava {
	public static void main(String[] args) {
		
		// There are 3 ways in which we can create the String Buffer in Java
		StringBuffer sb1 = new StringBuffer(); // default buffer
		StringBuffer sb2 = new StringBuffer("Unmesh"); // String buffer with value initialized in it
		StringBuffer sb3 = new StringBuffer(30); // String buffer with capacity 30
		
		System.out.println("Capacity of sb1 is: " + sb1.capacity());
		System.out.println("Capacity of sb3 is: " + sb3.capacity());
		
		System.out.println();
		
		StringBuffer sb = new StringBuffer();
		sb.append("We are Developers of Java"); // add value in our stringBuffer
		sb.insert(6, " the"); // insert the at index 2 in String buffer
		sb.replace(11, 21, "developers"); // replace value at index 11 to 20 (21 is excluded) i.e replace Developers with developers
		sb.delete(7, 11); // delete value at index 7 to 10 i.e delete the
		
		// To print our String Buffer in Java
		System.out.println(sb);
		
		// Reversing our String 
		System.out.println("Original String is: " + sb2);
		sb2.reverse();
		System.out.println("Reversed String is: " + sb2);
		
		System.out.println();
		
		// To Convert StringBuffer into String we use following function
		String str = sb.toString();
		System.out.println("The String is : " + str);
		
		System.out.println("String after Removing spaces are: " + str.replaceAll("\\s","")); // replace all the spaces with string
		
		System.out.println();
		
		// Splitting of our String 
		String arr = "Kunal,Yash,Ritesh,Nimish,Rahul";
		String[] names = arr.split(","); // creates arrays by splitting through ,  
		System.out.println(Arrays.toString(names));
		
		System.out.println();
		
		// Rounding off our Elements
		DecimalFormat df = new DecimalFormat("00.000"); // rounding off till 3 decimal places
		System.out.println("Fromated Format is: " + df.format(7.13));
	}
}
