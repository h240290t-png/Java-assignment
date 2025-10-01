public class App {
    public static void main(String[] args) {
        Account Zano = new Account("Zano");  
        Account Muworera = new Account("Muworera");

        Zano.deposit(300.0);
         System.out.println("Balance after deposit: " + Zano.getBalance());

        Muworera.deposit(500.0);
        System.out.println("Balance after deposit: "  + Muworera.getBalance());

        Zano.withdraw(100.00);
        System.out.println("Balance after withdraw: " + Zano.getBalance());

        Muworera.withdraw(30.00);
        System.out.println("Balance after withdraw: "  + Muworera.getBalance());
    }
}

