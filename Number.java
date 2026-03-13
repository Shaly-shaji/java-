import java.util.Scanner;

public class Number
{
    void sum(double a, double b)
    {
        System.out.println("\nSum of one number = " + (a+b));
    }

    void sum(int a, int b , int c)
    {
        System.out.println("\nSum of two numbers = " + (a + b+c));
    }

    void sum(float a, float b, float c,float d)
    {
        System.out.println("\nSum of three numbers = " + (a + b + c+d));
    }

    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter two double numbers:");
        double a = s.nextDouble();
        double b = s.nextDouble();

        System.out.println("Enter three int numbers:");
        int a= s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        System.out.println("Enter four float values number:");
        float a = s.nextFloat();
        float b= s.nextFloat();
        float c = s.nextFloat();
        float d = s.nextFloat();

        Number ob = new Number();

        ob.sum(a,b);
        ob.sum(a,b,c);
        ob.sum(a,b,c,d);
    }
}