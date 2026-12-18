package week4;
class googleaccount{
    int id;
    String pwd;

    public int getId() {
        return id;
    }

    public googleaccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}

public class GoogleEx {
    public static void main(String[] args) {
        googleaccount obj =new googleaccount(101,"1234");
        obj.setPwd("1111");
        System.out.println(obj.pwd);
    }
}
