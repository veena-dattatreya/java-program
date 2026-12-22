package file_handling_IOException;
import java.io.*;

public class Example6 {

	public static void main(String[] args) {
   try {
	   FileReader f=new FileReader("E:\\core_java\\file4");
	   
	   try
	   {
		   int i=f.read();
		   while(i!=-1)
		   {
			   System.out.print((char)i);
			   i=f.read();
		   }
	   }
	   
	   
   
catch(IOException e)
{
	System.out.println("please enter the valid path");
}
   }   
	   catch(FileNotFoundException i)
	   {
		   
	   }
	}

}
