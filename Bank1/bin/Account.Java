class Account extends Bank{
    Public Bank(String AccountName){
        super(String AccountName);

    }
    protected void RecordTrans(String transcation){
        try(BufferedWriter BankFile = new BufferedWriter(new FileWriter("BankDetails.txt",true))){
            BankFile.write(AccountName + ":" + transcation + "Balance: "+ Balance);
            BankFile.newLine();

        }catch(IOException e){
            system.out.print("Error"+e.getMessage());
        }
   }

    Public void withdraw(double amount){
        if(amount <= Balance){
        Balance -= amount;
        RecordTrans("You have successfully withdrawed "+ amount +" your new balance is " + balance);
        }
         else{
        system.out.print("You have insufficient funds");
        }
    }

    Public void deposit(double amount){
        if(amount > Balance){
            Balance += amount;
            RecordTrans(" You have suceesfully deposited " + amount + " Your new balance is " + Balance);
        }
        else{
            system.out.print("Have not deposited anything into your account");
        }
    }

    Public double getBalance(double Balance){
        return Balance;

    }

    @override
    public void deposit(){}
    @override
    public void withdraw(){};



}
