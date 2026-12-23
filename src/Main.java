//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Hello, user. Plese type your full name here:");
        String username = sc.nextLine();
        System.out.println("Plese type your account type here:");
        String account = sc.nextLine();


        System.out.println("Insert your account balance");
        double balance = sc.nextDouble();

        int menu = 0; // variable we'll be using to keep the option for the menu the user especifies
        System.out.println("Welcome to the menu!");
        System.out.println("*****************************");
        System.out.println("\nClient name: " + username);
        System.out.println("Account type: " + account);
        System.out.println("\n*****************************");

        String menus = """
                     ** Select your operation **
                        - Type 1 to check your account balance.
                        - Type 2 to deposit funds.
                        - Type 3 to transfer funds.
                        - Type 4 to leave the program
                     **
                """;
        while (menu != 4) {
            System.out.println("\n" + menus);
            menu = sc.nextInt();
            if (menu == 1) {
                System.out.println("\nYour current balance is $" + balance + ". ");


            } else if (menu == 2) {
                System.out.println("\nType how much you want to add to your account.");
                balance += sc.nextDouble();
                System.out.println("\nYour new balance is $" + balance + ". ");


            } else if (menu == 3) {
                System.out.println("\nType how much you want to transfer from your account.");
                double amount = sc.nextDouble();
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("\nYour new balance is $" + balance + ". ");
                } else {
                    System.out.println("\nTransfer value is higher than account balance!");
                }
            } else if (menu != 4) {
                System.out.println("\nInvalid input, please try again");

            }
        }

        System.out.println("\nLogging off now, " + username +". Until next time!");




    }
}