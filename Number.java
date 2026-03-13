import java.util.Scanner;

public class Number
{
    void sum(double a, double b)
    {
        System.out.println("\nSum of one number = " + (a+b));
    }

    void sum(int u1, int u2 , int u3)
    {
        System.out.println("\nSum of two numbers = " + (u1 +u2+u3));
    }

    void sum(float k1, float k2, float k3,float k4)
    {
        System.out.println("\nSum of three numbers = " + (k1+ k2 + k3+k4));
    }

    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter two double numbers:");
        double a = s.nextDouble();
        double b = s.nextDouble();

        System.out.println("Enter three int numbers:");
        int u1= s.nextInt();
        int u2 = s.nextInt();
        int u3 = s.nextInt();
        System.out.println("Enter four float values number:");
        float k1= s.nextFloat();
        float k2= s.nextFloat();
        float k3 = s.nextFloat();
        float k4 = s.nextFloat();

        Number ob = new Number();

        ob.sum(a,b);
        ob.sum(u1,u2,u3);
        ob.sum(k1,k2,k3,k4);
    }
}