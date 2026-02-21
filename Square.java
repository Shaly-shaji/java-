public class Square
{
    int side;
    void getdata(int si)
    {
        side=si;
    }
    int calArea()
    {
        return side*side;
    }
    public static void main(String args[])
    {
        Square s = new Square();
        s.getdata(4);
        System.out.println("Area of square="+s.calArea());
    }
}