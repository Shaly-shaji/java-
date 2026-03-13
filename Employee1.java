import java.util.Scanner;
 class Employee
{
    int eno;
    String name;
    Employee(int e,String n)
    {
        eno=e;
        name=n;
    }
    
    void display()
    {
        System.out.println("Employee Details");
        System.out.println(".................");
        System.out.println("Empid:"+eno);
        System.out.println("Employee Name:"+name);
    }
}
 class Employee1
{
      public static void main(String args[])
    {
        Employee ob=new Employee(201,"Ammu");
        ob.display();
    }
       
}