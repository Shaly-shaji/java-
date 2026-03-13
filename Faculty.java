import java.util.Scanner;
public class Faculty
{
    int age;
    String name;
    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("\n\nEnter Faculty Name");
        name=scan.nextLine();
        System.out.println("\n Enter Age");
        age=scan.nextInt();
    }
    void display()
    {
        System.out.println("employee name:"+name);
        System.out.println("employee no:"+age);
    }
    public static void main(String args[])
    {
        Faculty f=new Faculty();
        f.getdata();
        System.out.println("\n Faculty details\n");
        System.out.println("\n\n..........");
        f.display();
    }
}