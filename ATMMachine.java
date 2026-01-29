import java.util.*;

class ATM {
    float Balance;          // OK
    int PIN = 5678;         // OK

    public void checkpin() {
        System.out.println("Enter your secret pin no.: ");
        Scanner sc = new Scanner(System.in);
        int enteredpin = sc.nextInt();

        if (enteredpin == PIN) {
            menu();
        } else {
            System.out.println("Enter a valid pin");
        }
    }

    public void menu() {
        System.out.println("Enter your Choice: ");
        System.out.println("1. check A/c Balance");
        System.out.println("2. withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.println("4. exit");

        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();

        if (opt == 1) {
            checkBalance();
        }
        else if (opt == 2) {
            withdrawMoney();
        }
        else if (opt == 3) {          // ❌ was opt==1
            depositMoney();
        }
        else if (opt == 4) {
            return;
        }
        else {
            System.out.println("Enter a valid choice");
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + Balance);
        menu();
    }

    public void withdrawMoney() {
        System.out.println("Enter Amount to withdraw");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        if (amount > Balance) {
            System.out.println("Insufficient Balance");
        } else {
            Balance = Balance - amount;
            System.out.println("Money withdrawal successful");
        }
        menu();
    }

    public void depositMoney() {
        System.out.println("Enter the Amount");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();

        Balance = Balance + amount;   // ❌ balance → Balance
        System.out.println("Money deposited successfully");
        menu();
    }
    
}

public class ATMMachine {
    public static void main(String[] args) {
        ATM obj = new ATM();
        obj.checkpin();
    }
}
