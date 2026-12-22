package basicjava;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileException {

	public static void main(String[] args) throws IOException 
	{
		/*File f=new File("C:\\Users\\veena\\OneDrive\\Desktop\\Exception1\\veena1.text");
		f.createNewFile();
		
		try {
			FileWriter fw = new FileWriter("C:\\Users\\veena\\OneDrive\\Desktop\\Exception1\\Jeevan.txt");
			fw.write("Hai ,How are you");
			fw.flush();
			}
		catch(Exception e)
		{
			System.out.println("Exception");
		}
		*/
		FileReader fr = new FileReader("C:\\Users\\veena\\OneDrive\\Desktop\\Exception1\\Jeevan.txt");
		int i=fr.read();
		while(i!=-1)
		{
			System.out.println((char)i);
			i=fr.read();
		}

	}

}
