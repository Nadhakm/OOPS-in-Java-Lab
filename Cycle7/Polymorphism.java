
class Sample
{
    int a=5;
    void display()
    {
        System.out.println("Superclass a="+a);
    }
}

class New extends Sample
{
    int b=10;
    void display()
    {
        System.out.println("Subclass b="+b);
        super.display();
    }
}

public class Polymorphism
{
    public static void main(String[] args)
    {
//        Sample s=new Sample();
        New n=new New();
//        s.display();
        n.display();
    }
}