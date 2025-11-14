class Rectangle
{
    int length;
    int breadth;

    public void printDimensions()
    {
        System.out.println(this.length);
        System.out.println(this.breadth);
    }
    Rectangle()
    {

    }
    Rectangle(Rectangle r)
    {
        this.length=r.length;
        this.breadth=r.breadth;
    }
}

public class copyConstructor
{
    public static void main(String[] args)
    {
        Rectangle r1=new Rectangle();
        r1.length=4;
        r1.breadth=2;

        Rectangle r2=new Rectangle(r1);

        System.out.println("Dimensions of r1: ");
        r1.printDimensions();
        System.out.println("Dimensions of r2: ");
        r2.printDimensions();
    }
}