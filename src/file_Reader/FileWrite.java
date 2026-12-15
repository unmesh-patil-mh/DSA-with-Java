package file_Reader;

import java.io.IOException;
import java.io.InputStreamReader;

public class FileWrite {
	public static void main(String[] args) {
		try(InputStreamReader isr = new InputStreamReader(System.in)){
			
			// TAKING INPUT OF LETTER FROM OUR USERS 
			System.out.println("Enter Some Letters : ");
			int letter = isr.read(); // STROING ASCII VALUE FORMAT
			
			while(isr.ready()) { // WHILE LETTERS ARE NOT EMPTY WE WILL READ IT 
				System.out.print((char) letter); // DISPLAY ALL THE LETTERS STORED
				letter = isr.read(); // READING THE REMAINING LETTERS AGAIN
			}
			
			isr.close(); // CLOSING OUR INPUTSTREAMREADER
			System.out.println();
			
		}catch(IOException e) { // CATING ANY EXCEPTION IF OCCUR 
			System.out.println(e.getMessage());
		}
	}
}
