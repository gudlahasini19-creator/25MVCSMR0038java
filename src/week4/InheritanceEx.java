package week4;
class Hasinimother{
    int height(){
        return 4;
    }
}
class Hasini extends Hasinimother{
    int height() {
        return 5;
    }
}
public class InheritanceEx {
    public static void main(String[] args){
        Hasini obj = new Hasini();
        System.out.println(obj.height());

    }
}