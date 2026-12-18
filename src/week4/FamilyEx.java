package week4;
class grandmother{
    void chubby(){
        System.out.println("soooooo cuteee");
    }

}
class mother extends grandmother{

}
class daughter extends mother{
    void engineer(){
        System.out.println("iam an engineer");
    }

}
public class FamilyEx {
    public static void main(String[] args) {
//        daughter obj=new daughter();
//        obj.engineer();
        grandmother obj=new grandmother();
        obj.chubby();
    }
}