// Program 7
// javac bank.java
// java Bank

class Bank {

    static int accNo = 10001;
    float balance = 1000;

    Bank() {
        System.out.println("Account No: " + accNo);
        accNo++;
    }

    void deposit(float amount) {
        balance = balance + amount;
        System.out.println("Balance after deposit: " + balance);
    }

    void withdraw(float amount) {
        if (balance > amount) {
            balance = balance - amount;
            System.out.println("Balance after withdraw: " + balance);
        } else {
            System.out.println("Not enough balance");
        }
    }

    public static void main(String args[]) {

        Bank b1 = new Bank();
        b1.deposit(500);
        b1.withdraw(200);

        Bank b2 = new Bank();
        b2.deposit(1000);
        b2.withdraw(1500);
    }
}