// Abstract class
abstract class ATM {
    abstract void transaction();

    void welcome() {
        System.out.println("Welcome to ATM");
    }
}

// Child class
class Withdraw extends ATM {
    @Override
    void transaction() {
        System.out.println("Money Withdrawn Successfully");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        ATM atm = new Withdraw();
        atm.welcome();
        atm.transaction();
    }
}
