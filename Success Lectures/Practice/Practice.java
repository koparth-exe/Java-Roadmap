class Student
{
    String name;
    int roll, std;
}
class Practice
{
    public static void main(String[] args)
    {
        Student obj1 = new Student();
        obj1.name = "Parth Korgaonkar";
        obj1.roll = 10;
        obj1.std = 11;

        System.out.println(obj1.name);
        System.out.println(obj1.roll);
        System.out.println(obj1.std);

        Student obj2 = new Student();
        obj2.name = "Soham Kolhe";
        obj2.roll = 11;
        obj2.std = 12;
        System.out.println(obj2.name);
        System.out.println(obj2.roll);
        System.out.println(obj2.std);
    }
}