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
        System.out.println("Account type: "+ account);
        System.out.println("\n*****************************");


        while(menu != 4){
            System.out.println("\nType 1 to check your account balance.");
            System.out.println("\nType 2 to deposit funds.");
            System.out.println("\nType 3 to transfer funds.");
            System.out.println("\nType 4 to leave the program.");
            System.out.println("\n*****************************");

            menu = sc.nextInt();
            switch(menu){

                case 1:
                    System.out.println("Your current balance is $"+ balance +". ");
                    break;

                case 2:
                    System.out.println("Type how much you want to add to your account.");
                    balance += sc.nextDouble();
                    break;
                case 3:
                    System.out.println("Type how much you want to transfer from your account.");
                    break;
            }


        }
        System.out.println("Logging off now, " + username +". Until next time!");




    }
}