public class encapsulation {
    public static void main(String[] args) {
        bank ba= new bank();
        ba.deposite(500);
        System.out.println("Total balance: "+ba.printbalance());
        ba.withdraw(300);
        System.out.println("Total balance: "+ba.printbalance());
    }   
}
class bank{
    private double balance;
    public void deposite(int amount){
        balance=balance+amount;
    }
    public void withdraw(int amount){
        balance=balance-amount;
    }
    public double printbalance(){
        return balance;
    }

}