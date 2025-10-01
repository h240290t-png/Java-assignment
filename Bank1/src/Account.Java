import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Account {
    private String owner;
    private double balance;

    public Account() {
        this.owner = "Unknown";
        this.balance = 0.0;
    }

    public Account(String owner) {
        this.owner = owner;
        this.balance = 0.0;
    }
    public void withdraw(double amount){
        if (amount > balance){
            balance -= amount;
            System.out.println(owner + "you have succefully withdrawed " + amount)
        }else{
            System.out.println("You have insufficient funds ")
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(owner + " You have deposited: " + amount + " into your account");
        } else {
            System.out.println("Error");
        }
    }

    public double getBalance() {
        return balance;
    }

    protected void record_to_file(String transaction_id){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName:"README.txt",append:true))){
            writer.write(owner + ": " + transaction_id + "Balance "+ balance);
            writer.newLine();
        }catch(IOException e){
            System.out.println("Error " + e.getMessage());
        }
    }
}

