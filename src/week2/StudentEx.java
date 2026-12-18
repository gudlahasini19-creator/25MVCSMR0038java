package week2;
class Student{
    int id;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    String name;

}

public class StudentEx {
    public static void main(String[] args) {
        Student obj=new Student(1,"Hasini");
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
