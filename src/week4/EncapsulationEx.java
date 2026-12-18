package week4;

class Student{
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id>0){
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class EncapsulationEx  {
    public static void main(String[] args) {
        Student obj=new Student();
        obj.setId(-101);
        System.out.println(obj.getId());

    }

}
/*
encapsulation:
binding data and methods together in an single entity (to protect data through methods)
keep variables private
access variables through methods (which are public)
 */

