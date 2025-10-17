import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        ArrayList<Student> students = StudentDatabase.loadStudents();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Student Database System ===");
        if (!students.isEmpty()) {
            System.out.println("Loaded " + students.size() + " students from file.");
        }
        else
        {
            System.out.println("No saved students found.");
        }

        while (running)
        {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice)
            {
                case "1":
                    addStudent(students, sc);
                    break;
                case "2":
                    viewStudents(students);
                    break;
                case "3":
                    if (StudentDatabase.saveStudents(students))
                    {
                        System.out.println("Students saved successfully.");
                    }
                    break;
                case "4":
                    System.out.print("Save before exit? (y/n): ");
                    String ans = sc.nextLine().trim();
                    if (ans.equalsIgnoreCase("y")) StudentDatabase.saveStudents(students);
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        sc.close();
        System.out.println("Goodbye.");
    }

    private static void printMenu()
    {
        System.out.println();
        System.out.println("1) Add Student");
        System.out.println("2) View Students");
        System.out.println("3) Save Students");
        System.out.println("4) Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent(ArrayList<Student> students, Scanner sc)
    {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter student ID: ");
        String id = sc.nextLine().trim();
        double grade = 0;
        while (true)
        {
            System.out.print("Enter grade: ");
            String g = sc.nextLine().trim();
            try
            {
                grade = Double.parseDouble(g);
                break;
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid number format.");
            }
        }
        students.add(new Student(name, id, grade));
        System.out.println("Student added.");
    }

    private static void viewStudents(ArrayList<Student> students)
    {
        if (students.isEmpty())
        {
            System.out.println("No students found.");
            return;
        }
        System.out.println("--- Student List ---");
        for (int i = 0; i < students.size(); i++)
        {
            System.out.printf("%d. %s%n", i + 1, students.get(i));
        }
    }
}