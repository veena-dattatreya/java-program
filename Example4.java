package file_handling_IOException;
import java.io.*;

public class Example4 {

	public static void main(String[] args) {
		try {
		FileWriter f=new FileWriter("E:\\core_java\\file4.txt");
		
			f.write("Hi,this is veena");
			f.flush();
		}
		catch(IOException e)
		{
		System.out.println("please provide correct path");	
		}
		
		

	}

}
