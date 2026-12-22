package file_handling_IOException;
import java.io.File;
import java.io.IOException;

public class Example {

	public static void main(String[] args) {
		File f=new File("E:\\core_java\\file1.txt");
		try {
		f.createNewFile();
		}
		catch(IOException e)
		{
			System.out.println("please provide correct path");
		}

	}

}
