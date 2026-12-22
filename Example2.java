package file_handling_IOException;
import java.io.*;

public class Example2 {

	public static void main(String[] args) {
		File f=new File("E:\\core_java\\file2.txt");
				try {
					f.createNewFile();
				}
		catch(IOException e)
		{
			System.out.println("please provide correct path");
		}

	}

}
