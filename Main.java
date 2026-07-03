public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("Alice Namono");
        SavingsAccount savings = new SavingsAccount("SAV001", 500.0, 5.0);
        CurrentAccount current = new CurrentAccount("CUR001", 200.0, 100.0);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(100);
        System.out.println("Savings withdraw 50 >>> " + savings.withdraw(50));
        System.out.println("Savings withdraw 10000 (should fail) >>> " + savings.withdraw(10000));

        current.withdraw(250);
        System.out.println("Current balance after overdraft withdrawal >>> " + current.getBalance());

        savings.addInterest();
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("Customer total worth >>> " + customer.totalWorth());
    }
}