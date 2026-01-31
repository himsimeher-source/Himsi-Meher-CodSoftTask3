import java.util.Scanner;
class BankAccount{
    private double balance;
 
    public BankAccount(double initialBalance)
    {
         this.balance = initialBalance;
    }
    
    public double getBalance()
    {
         return balance;
    }

    public void deposit(double amount){
      if(amount > 0)
      {
         balance += amount;
         System.out.println("Deposit successfully. New Balance:$" + balance);
      }
      else
      {
         System.out.println("Invalid deposit amount. Please enter valid deposit amount");
      }
    }
    public void withdraw(double amount){
      if (amount>0 && amount<=balance)
      {
         balance -= amount;
         System.out.println("Withdraw successful. New Balace:$" + balance);
      }
      else if(amount > balance)
      {
         System.out.println("Insufficient balance"+balance);
      }
      else
      {
         System.out.println("Invalid withdrawal amount.");
      }
    }
    public void checkBalance(){
       System.out.println("Your current balance is $"+ balance);
      }
    }
    class ATM{
       private BankAccount account;
       private Scanner scanner;

       public ATM(BankAccount account){
          this.account = account;
          this.scanner = new Scanner(System.in);
       }
       
       public void displayMenu(){
          System.out.println("\n ATM Menu");
          System.out.println("1.Check Balance"); 
          System.out.println("2.Deposit");
          System.out.println("3.Withdraw");
          System.out.println("4.Exit");
          System.out.println("Choose an option");
       }
       public void run(){
          boolean running = true;
          while(running){
            displayMenu();
            int choice = scanner.nextInt();
            switch(choice){
               case 1:
                 account.checkBalance();
                 break;
               case 2:
                 System.out.println("Enter deposit amount:");
                 double depositAmount = scanner.nextDouble();
                 account.deposit(depositAmount);
                 break;
               case 3:
                 System.out.println("Enter withdrawal amount:");
                 double withdrawAmount = scanner.nextDouble();
                 account.withdraw(withdrawAmount);
                 break;
               case 4:
                 System.out.println("Thankyou for using ATM Goodbye!");
                 running = false;
                 break;
               default:
                System.out.println("Invalid Option. Please try again.");
          }
       }
     scanner.close();
   }
}
public class ATMInterface{
   public static void main (String [] args){
      BankAccount account = new BankAccount(1000.00);
         
      ATM atm = new ATM(account);
      atm.run();
   }
}