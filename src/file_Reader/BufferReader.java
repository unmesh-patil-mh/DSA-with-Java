package file_Reader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferReader {
	// BUFFER READER IS THE READER WHICH READS OUR CHARACTER STREAM 
	// IT CONVERTS OUT BIT STREAM TO CHARACTER STREAM AND READ THE COMPLETE LINE 
	
	public static void main(String[] args) {
		
		try(BufferedReader br = new BufferedReader(new FileReader("src/Reader.txt"))){
			String line = br.readLine();
			
			while(line != null) {
				System.out.print(line);
				line = br.readLine();
			}
			
			br.close();
			System.out.println();
			
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
