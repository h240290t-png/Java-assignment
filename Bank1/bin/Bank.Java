abstract class Bank{
    String AccountName;
    double Balance;

    abstract public void withdraw();
    abstract public void deposit();
    abstract public double getBalance();

    Public Bank(String AccountName){
        this.Account = AccountName;
        this.Balance = 0;
    }

}