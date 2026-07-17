class Student
{
    int age;
    int prn;
    String name;

   // Student()
    //{
      //  age=18;
        //prn=250701;
        //name="youssouf";
    //}
    Student( int a, int p, String n )
    {
        name=n;
        age=a;
        prn=p;
    }
    
    Student(Student m)
    {
        this.name=m.name;
        this.age=m.age;
        this.prn=m.prn;
    }

    void show()
    {
    System.out.println("name: " +name);
    System.out.println("age: " +age);
    System.out.println("prn: " +prn);
    }

}

public class Haiga
{
    public static void main(String[] args)
    {
    System.out.println(" inside main");
    Student s1 = new Student(13, 191010, "haiga");
    s1.show();
    }


}
