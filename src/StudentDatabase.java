import java.io.*;
import java.util.ArrayList;

public class StudentDatabase
{
    private static final String FILE_NAME = "students.ser";

    public static ArrayList<Student> loadStudents()
    {
        ArrayList<Student> students = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) return students;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f)))
        {
            Object obj = in.readObject();
            if (obj instanceof ArrayList)
            {
                students = (ArrayList<Student>) obj;
            }
        }
        catch (InvalidClassException e)
        {
            System.out.println("Error: Class version mismatch. Data file may be incompatible.");
        } catch (IOException e)
        {
            System.out.println("Error reading the file. It may be corrupted.");
        }
        catch (ClassNotFoundException e)
        {
            System.out.println("Error: Class not found.");
        }
        return students;
    }

    public static boolean saveStudents(ArrayList<Student> students)
    {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            out.writeObject(students);
            out.flush();
            return true;
        }
        catch (IOException e)
        {
            System.out.println("Error saving students.");
            return false;
        }
    }
}