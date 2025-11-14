class Student
{
    public String name;
    public static String college;

    public void printInfo()
    {
        System.out.println(this.name);
        System.out.println(this.college);
    }
}

public class singleInstance
{
    public static void main(String[] args)
    {
        Student.college="RIT";
        Student s1=new Student();
        s1.name="Nadha";

        Student s2=new Student();
        s2.name="Fasil";

        s1.printInfo();
        s2.printInfo();    
        
    }
}    