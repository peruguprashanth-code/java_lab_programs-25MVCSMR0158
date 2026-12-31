class Bankaccount {
    private double balance;

    public void setbalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("negative balance not allowed");

        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Bankaccountexample {
    public static void main(String[] args) {
        Bankaccount n1 = new Bankaccount();
        n1.setbalance(5000);
        System.out.println("balance:" + n1.getBalance());
        n1.setbalance(-2000);
        System.out.println("balance:" + n1.getBalance());
    }

}
