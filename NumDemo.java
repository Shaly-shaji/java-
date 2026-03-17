class Number
{
    int num;
   
    Number(int n)
    {
      num=n;
    }
void display()
{
    System.out.println("Number is:"+num);
}
void findLowest(int n1,int n2)
{
    if(n1<n2)
    {
        System.out.println("\n  Lowest number is:"+n1);
    }
   
    else
    {
          System.out.println("Lowest number is:"+n2);
    }
}
}
public class NumDemo
{
    public static void main(String[] args)
    {
    Number obj1=new Number(5);
    Number obj2=new Number(6);
   
    System.out.println("Number");
    System.out.println("------------------");

      obj1.display();
      obj2.display();
       obj1.findLowest(obj1.num,obj2.num);
       }
}