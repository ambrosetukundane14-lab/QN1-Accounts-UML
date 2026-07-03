public class TestDriver {
    public static void main(String[] args) {
        // Create customer
        Customer customer = new Customer("John Doe");
        
        // Create accounts
        SavingsAccount savings = new SavingsAccount("SA001", 1000.0);
        CurrentAccount current = new CurrentAccount("CA001", 500.0, 200.0);
        
        // Add accounts to customer
        customer.addAccount(savings);
        customer.addAccount(current);
        
        // Test operations
        savings.deposit(200);
        savings.addInterest(5);
        current.withdraw(600);
        
        // Display statements
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: " + customer.totalWorth());
    }
}