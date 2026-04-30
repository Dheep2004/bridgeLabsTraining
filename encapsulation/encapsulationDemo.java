package encapsulation;
class BankAccount{
    private int balance;
    public void setBalance(int amount){
        if (amount < 0) {
        System.out.println("Invalid amount");
    } else if (amount > 1000000) {
        System.out.println("Limit exceeded");
    } else {
        balance = amount;
    }
    }
    public int getBalance(){
        return balance;
    }
}

public class encapsulationDemo {
    public static void main(String[] args){
        BankAccount acc = new BankAccount();
        acc.setBalance(5000);
        System.out.println("Balance: " + acc.getBalance());
    }
    
}
