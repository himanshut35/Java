package JavaDemos;

import java.io.*;

public class D38FileHandling {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		File f1 = new File("D:\\files\\FILES1.txt"); // create file or read file
		
		FileWriter fw= new FileWriter(f1); // create a bridge/channel using FilrWriter
		
		BufferedWriter bw= new BufferedWriter(fw); //use BufferWriter to write char by char
		
		bw.write("Himanshu tomar /n tttttt"); // writing in file..we can write as many lines as we want.
		bw.newLine();// it will move to new line
		bw.write("fekgjfghrfkhfgkrfgvkrfgvkhghrfgkgrfffffffffgfgfgfgfgfgfwgfgefgfrgjrtfjkrfgkjfrgkkr");
		bw.close(); // remember to close the BufferedWriter object

	}

}
