import java.util.Arrays;
import java.util.Scanner;
public class SortString
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        String strElement;
        System.out.println("enter the number of strings:");
        int n=s.nextInt();
        String str[]=new String[n];
        System.out.println("enter the string:");
        for(int i=0;i<n;i++)
        {
            str[i]=s.next();
        }
        Arrays.sort(str);
        System.out.println("\n Sorted String:");
        for(String word:str)
        {
            System.out.println(word);
        }
        s.close();

    }
}