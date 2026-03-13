import java.util.Scanner;
 class Emp
{
    int empid;
    String empname;
    double ta,da,hra,tax,basic,netsalary;
    void getdata()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter Employee ID:");
        empid=sc.nextInt();
        System.out.println("enter employee name:");
        empname=sc.next();
        System.out.println("Enter basic salary:");
        basic=sc.nextDouble();
        System.out.println("Enter TA:");
        ta=sc.nextDouble();
         System.out.println("Enter DA:");
        da=sc.nextDouble();
        System.out.println("Enter HRA:");
        hra=sc.nextDouble();
         System.out.println("Enter tax:");
        tax=sc.nextDouble();
        }
        void calc()
        {
            netsalary=(basic+ta+da+hra)-tax;
        }
        void display()
        {
            System.out.println("\n Employee ID:"+empid);
            System.out.println("\n Employee name:"+empname);
            System.out.println("\n Net salary::"+netsalary);
        }

}
 class EmpSalary
{
    public static void main(String args[])
    {
        Emp e =new Emp();
        e.getdata();
        e.calc();
        e.display();
    }
}