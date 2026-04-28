interface Bank {
    void deposit(double amt);
}

class Customer {
    String name = "Rahul";
}

class Account extends Customer implements Bank {
    double balance;

    public void deposit(double amt) {
        balance += amt;
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Account a = new Account();
        a.deposit(5000);
    }
}