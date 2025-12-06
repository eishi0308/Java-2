/*
 * This is a class to hold the File infomation.

 @author Eishi Sano
 * @version ver1.0.0
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.FileWriter;

public class File
{
    /**
    * Default constructor, having no any parameter
    */ 
    public File()
    {
        
    }
    

    /** method to read file
    * @return fileLines
    */
    public ArrayList<String> readFile()
    {   
        ArrayList<String> fileLines = new ArrayList<String>();
        try (FileReader reader = new FileReader("seasonObservations.txt"))
        {
            Scanner fileInput = new Scanner(reader);
            while (fileInput.hasNextLine())
            {
                String line = fileInput.nextLine();  
                fileLines.add(line);
            }
        }
        catch (Exception e)
        {
            System.out.println("Error in reading from file! Exiting...");
        }
        return fileLines;
    }

    /** method to write file
    *
    */
    public void writeFile(ArrayList<String> fileLines)
    {
        try (FileWriter writer = new FileWriter("seasonObservationsUpdated.txt"))
        {   
            for(String line: fileLines)
            {
                writer.write(line);
            }
        }
        catch (Exception e)
        {
            System.out.println("Error in writing to file! Exiting...");
        }
    }
}

