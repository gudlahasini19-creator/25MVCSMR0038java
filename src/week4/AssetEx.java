
package week4;

class prem {
    int asset() {
        return 500000;
    }
}

class melroy extends prem {
    int asset() {
        return 600000;
    }
}

public class AssetEx {
    public static void main(String[] args) {
        prem obj = new prem();
        System.out.println(obj.asset());
        melroy obj1 = new melroy();
        System.out.println(obj1.asset());
    }
}
