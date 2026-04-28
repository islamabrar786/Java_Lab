// Banking System using Multilevel Inheritance
class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient balance");
    }

    void displayBalance() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(String accNo, double bal, double rate) {
        super(accNo, bal);
        interestRate = rate;
    }

    void addInterest() {
        balance += balance * interestRate / 100;
    }
}

class FixedDepositAccount extends SavingsAccount {
    int maturityPeriod;

    FixedDepositAccount(String accNo, double bal, double rate, int period) {
        super(accNo, bal, rate);
        maturityPeriod = period;
    }

    void calculateMaturityAmount() {
        double maturityAmount = balance;
        for (int i = 0; i < maturityPeriod; i++) {
            maturityAmount += maturityAmount * interestRate / 100;
        }
        System.out.println("Maturity Amount: " + maturityAmount);
    }
}

class BankDemo {
    public static void main(String[] args) {
        FixedDepositAccount obj = new FixedDepositAccount("ACC123", 10000, 5, 12);

        obj.deposit(5000);
        obj.addInterest();
        obj.displayBalance();
        obj.calculateMaturityAmount();
    }
}