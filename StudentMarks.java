import java.util.*;
class Student
{
    private static int idcounter=1;
    private String id;
    private String name;
    private double marks;

    Student(String name,double marks)
    {
        this.id=String.valueOf(idcounter++);
        this.name=name;
        this.marks=marks;
    }

    public String getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public double getMarks()
    {
        return marks;
    }

    public void setId(String id)
    {
        this.id=id;
    }
    public void setName(String name)
    {
        this.name=name;
    }   
    public void setMarks(double marks)
    {
        this.marks=marks;
    }
    public String toString()
    {
        return "ID:"+id+" "+"\nName:"+name+" "+"\nMarks:3"+marks;
    }

}

public class StudentMarks
{
    private static ArrayList<Student> s=new ArrayList<>();
    private static Scanner sc=new Scanner (System.in);

    public static void main(String args[])
    {
       
        int choice;
        do
        {
            System.out.println("\n---------Student Record Management System-----------");
            System.out.println("\n1.Add Students\n2.view Students\n3.Update Students\n4.Delete Students\n5.Exit");
            System.out.println("Enter your choice");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
            case 1:addStudent();break;
            case 2:viewStudent();break;
            case 3:updateStudent();break;
            case 4:deleteStudent();break;
            case 5:System.out.println("Exiting.....Thankyou");break;
            default :
                System.out.println("Invalid Choice! Please Try again");
                break;
            }
        }while(choice !=5);
    }

    private static void addStudent()
    {
    
        System.out.println("Enter the Student name:");
        String name=sc.nextLine();
        System.out.println("Enter the Student marks:");
        double marks=sc.nextDouble();
        
        s.add(new Student(name,marks));
        System.out.println("Student record are successfully added");
    }

    private static void viewStudent()
    {
        if(s.isEmpty())
            System.out.println("No Record is Founded");
        else
        {
            System.out.println("\n-----List Of Students------");
            for(Student stu:s)
            {
                System.out.println(stu);
            }
        }
    }

    private static void updateStudent()
    {
        System.out.println("Enter the Student Id to update:");
        String id=sc.nextLine();
        int choice;
        for(Student stu:s)
        {
            if(stu.getId().equals(id))
            {
            System.out.println("enter the choice to update:\n1.Name\n2.Marks\n3.Both");
            choice=sc.nextInt();
            sc.nextLine();
            if(choice==1)
            {
                System.out.println("Enter new Name:");
                String name=sc.nextLine();
                stu.setName(name);
                System.out.println("Record Update Successfully");
                return;
            }
            else if(choice==2)
            {
                System.out.println("Enter the Marks:");
                double marks=sc.nextDouble();
                stu.setMarks(marks);
                System.out.println("Record Update Successfully");
                return;
            }
            else if(choice==3)
            {
            System.out.println("Enter new Name:");
            String name=sc.nextLine();
            System.out.println("Enter the Marks:");
            double marks=sc.nextDouble();

            stu.setName(name);
            stu.setMarks(marks);
            System.out.println("Record Update Successfully");
            return;
            }
        }
        System.out.println("Student not Found !");
    }
    }

    private static void deleteStudent()
    {
        System.out.println("Enter the Student Id to delete:");
        String id=sc.nextLine();

        for(Student stu:s)
        {
            if(stu.getId().equals(id))
            {
                s.remove(stu);
                System.out.println("Record deleted Successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }
}








