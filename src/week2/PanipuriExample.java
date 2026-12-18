package week2;
class ChatBandar{
    int puri;
    int katlet;
    void katletmaking(){
        System.out.println(katlet);
    }
    void purimaking(){
        System.out.println(puri);
    }
}

public class PanipuriExample {
    public static void main(String[] args) {
        ChatBandar obj=new ChatBandar();
        obj.katletmaking();
        obj.purimaking();
    }
}
