package JavaDemos;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class D39FileHandlingReadingFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		File f1=new File("D:\\files\\FILES1.txt");
		
		FileReader fr= new FileReader(f1);
		
		BufferedReader br= new BufferedReader(fr);
		 String str1= br.readLine();
		 String str2= br.readLine();
		System.out.println(str1);
		System.out.println(str2);
		
		
		
		//System.out.println(br.read());
		
		br.close();

	}
	

}
