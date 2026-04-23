package model;

public class BankAccount{

    private int accountNumber;
    private int blance;

    public BankAccount(int accountNumber, int blance){
        this.accountNumber = accountNumber;
        this.blance = blance;
    }

    // 入金
    public void deposit(int money) {
        if (money > 0) {
            System.out.println(money + "円を入金します。");
            blance += money;
        }
    }
    
    public void whithdraw(int money){
        if (blance > money && money > 0){
            System.out.println(money + "円を出金します。");
            blance -= money;
        }
    }

    public void getBalance(){
        System.out.println("現在の金額は"+blance+"円です。");
    }
}
