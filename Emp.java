import java.util.Scanner;
public class Emp
{
    int Empno;
    String name;
    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("\n\nEnter Employee Name");
        name=scan.nextLine();
        System.out.println("\n Enter Empno");
        Empno=scan.nextInt();
    }
    void display()
    {
        System.out.println("employee name:"+name);
        System.out.println("employee no:"+Empno);
    }
    public static void main(String args[])
    {
        Emp e=new Emp();
        e.getdata();
        System.out.println("\n Employee details\n");
        System.out.println("\n\n..........");
        e.display();
    }
}