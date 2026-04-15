package UtilityPackage;
import java.io.*;






public class FileHandler 
{

  
    public void readFile(String fileName) {

        try {
            
            FileReader fr = new FileReader(fileName);

            
            BufferedReader b = new BufferedReader(fr);

            String line;

           
            while (true) 
            {

                line = b.readLine();   

                if (line == null) 
                {     
                    break;
                }

                System.out.println(line); 
            }
            b.close();

        } 
        
        
        catch (Exception e) 
        {
            System.out.println("Error reading file");
        }
    }


    public void searchInFile(String filename, String keyword)
     {

        try 
        {
            FileReader fr = new FileReader(filename);
            BufferedReader b = new BufferedReader(fr);

            String line;

            while (true) 
            {

                line = b.readLine();

                        if (line == null) 
                        {
                            break;
                        }

                        if (line.contains(keyword)) 
                        {
                            System.out.println("Found: " + line);
                        }
            }


            
            b.close();

        } 
        catch (Exception e) 
        {
            System.out.println("Sorry, something went wrong . while searcong");
        }
    }
}