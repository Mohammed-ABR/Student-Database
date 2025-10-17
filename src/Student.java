import java.io.Serializable;

public class Student implements Serializable
{
    private static final long serialVersionUID = 1L;
    private String name;
    private String id;
    private double grade;

    public Student(String name, String id, double grade)
    {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    public String getName() { return name; }

    public String getId() { return id; }

    public double getGrade() { return grade; }

    public String toString()
    {
        return String.format("%s (ID: %s) - Grade: %.2f", name, id, grade);
    }
}