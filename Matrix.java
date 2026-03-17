import  java.util.Scanner;
public class Matrix
{
    public static void main(String args[])
    {
        int r,c,m,n;
        Scanner s=new Scanner(System.in);
        System.out.println("enter the no of rows:");
        r=s.nextInt();
        System.out.println("enter the no of columns:");
        c=s.nextInt();
        int A[][]=new int[r][c];
        System.out.println("enter the elements of Matrix");
        for(m=0;m<r;m++)
        {
            for(n=0;n<c;n++)
            {
                A[m][n]=s.nextInt();
            }
        }
        System.out.println("Matrix");
        System.out.println(".........");
    for(m=0;m<r;m++)
    {
        for(n=0;n<c;n++)
        {
            System.out.print(A[m][n]+"\t");
        }
        System.out.println();
         
    }
}
}