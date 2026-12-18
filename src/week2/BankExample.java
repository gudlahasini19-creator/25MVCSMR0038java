package week2;
class Bank{
    int amount;
    int draw;
    void deposite(int a){
        this.amount=a;
    }
    void checkbalance(){
        System.out.println(amount);
    }
    void withdraw(int b){
        this.draw=b;
        if (amount > draw) {
            System.out.println(amount - draw);
        }
        else{
            System.out.println("Insufficent balance");
        }
    }
}

public class BankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposite(1000);
        obj.checkbalance();
        obj.withdraw(500);
    }
}
