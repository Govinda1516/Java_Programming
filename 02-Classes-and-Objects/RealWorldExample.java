
import java.util.Scanner;

class BankAccount
{
    String accountHolder;
    double balance;

    void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        }
        else
        {
            System.out.println("Insufficient Balance");
        }
    }

    void display()
    {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }
}

public class RealWorldExample
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        BankAccount b1 = new BankAccount();

        System.out.print("Enter Account Holder Name: ");
        b1.accountHolder = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        b1.balance = sc.nextDouble();

        System.out.print("Enter Deposit Amount: ");
        double depositAmount = sc.nextDouble();

        b1.deposit(depositAmount);

        System.out.print("Enter Withdraw Amount: ");
        double withdrawAmount = sc.nextDouble();

        b1.withdraw(withdrawAmount);

        System.out.println("\nAccount Details:");
        b1.display();

    }
}
