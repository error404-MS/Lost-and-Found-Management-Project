
import java.io.*;

public class Entity
{
    File file;

    // Insert information into file
    public void insertInfo(Item obj)
    {
        try
        {
            file = new File("items.txt");

            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(obj.getId() + "|" +
                     obj.getName() + "|" +
                     obj.getCategory() + "|" +
                     obj.getType() + "|" +
                     obj.getLocation() + "|" +
                     obj.getDate() + "|" +
                     obj.getDescription());

            bw.newLine();
            bw.close();
        }
        catch(IOException ie)
        {
            System.out.println("Error saving information");
        }
    }

    // Delete selected information
    public void deleteInfo(String id)
    {
        try
        {
            file = new File("items.txt");

            File temp = new File("temp.txt");

            BufferedReader br = new BufferedReader(
                    new FileReader(file));

            BufferedWriter bw = new BufferedWriter(
                    new FileWriter(temp));

            String line;

            while((line = br.readLine()) != null)
            {
                String data[] = line.split("\\|", -1);

                if(!data[0].equals(id))
                {
                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();

            file.delete();
            temp.renameTo(file);
        }
        catch(IOException ie)
        {
            System.out.println("Error deleting information");
        }
    }
}
