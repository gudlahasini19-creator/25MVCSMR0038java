package week4;
class Mother{
    void love(){
        System.out.println("mother love children");
    }
    void ornaments() {
        System.out.println("5 tholas");
    };
    void asset() {
        System.out.println("5 acres of land given by mother");

    }
}
class Daughter extends Mother {
}

class Son extends Mother{

}
public class HirarchialEx {
    public static void main(String[] args) {
        Daughter d =new Daughter();
        System.out.println("Daughter");
        d.ornaments();

        Son s=new Son();
        System.out.println("son");
        s.asset();
    }
}