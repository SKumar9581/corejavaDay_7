package day_7;

import java.io.*;

public class ThrowsKeyword {
	static void readFile() throws IOException{
		FileReader file=new FileReader("Student.txt");
		file.close();
	}
	public static void main(String[] args) {
		try {
			readFile();
		}
		catch(IOException e) {
			System.out.println("file error");
		}
	}
}
