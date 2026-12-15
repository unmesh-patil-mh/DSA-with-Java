package file_Reader;

import java.io.FileReader;
import java.io.IOException;

public class FileRead {
	
	public static void main(String[] args) {
		
		// Try Block to read file
		try(FileReader fr = new FileReader("src/Reader.txt")){
			int letters = fr.read();
			
			while(letters != -1) {
				System.out.print((char) letters);
				letters = fr.read();
			}
			
			fr.close();
			System.out.println();
			
		}catch(IOException e) {
			System.out.print(e.getMessage());
		}
	}
}
