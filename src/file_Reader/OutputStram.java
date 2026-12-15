package file_Reader;

import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class OutputStram {
	public static void main(String[] args) {
		try(OutputStreamWriter osw = new OutputStreamWriter(System.out)){
			
			// We can write multiple datatypes using osw
			osw.write("Hello World"); // String
			osw.write(97); // integer
			osw.write(10); // new Line
			osw.write('A'); // char
			osw.write('\n'); // new Line
			
			char[] arr = "Hello World".toCharArray();
			osw.write(arr);
			
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
		
		// File Writer is Used to Write in Our File
		try(FileWriter fw = new FileWriter("src/Reader.txt")) {
			fw.write("Hii Unmesh");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		// IF YOU DONT WHANT TO DELETE THE PREVIOUSLY WRITTEN TEXT IN FILE JUST USE
//		try(FileWriter fw = new FileWriter("src/Reader.txt",true))
	}
}
