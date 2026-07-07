import java.util.Scanner;
public class SimpleBankingSystem {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double balance = 0;
        int choice;

        while(true){
            System.out.println("Welcome to Simple Banking System");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Please select an option: ");
            choice = input.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter amount to deposit: ");
                    double depositAmount = input.nextDouble();
                     if(depositAmount <= 0){
                        System.out.println("Invalid amount. Please enter a positive number.");
                    } else {
                        balance += depositAmount;
                        System.out.println("Deposit successful. Current balance: " + balance);
                    }
                    break;
                case 2:
                    System.out.println("Enter amount to withdraw: ");
                    double withdrawAmount = input.nextDouble();
                    if(withdrawAmount <= 0){
                        System.out.println("Invalid amount. Please enter a positive number.");
                    } else if(withdrawAmount > balance){
                        System.out.println("Insufficient balance. Current balance: " + balance);
                    } else {
                        balance -= withdrawAmount;
                        System.out.println("Withdrawal successful. Current balance: " + balance);
                    }
                    break;
                case 3:
                    System.out.println("Current balance: " + balance);
                    break;
                case 4:
                    System.out.println("Thank you for using Simple Banking System. Goodbye!");
                    input.close();
                    System.exit(0); 
                default:
                    System.out.println("Invalid option. Please select a valid option.");
                    break;
            }

        }
    }
    
}
