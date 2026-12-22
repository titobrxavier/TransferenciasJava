//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Hello, user. Plese type your full name here:");
        String username = sc.nextLine();

        System.out.println("Insert your account balance");
        double balance = 0;

        int menu = 0; // variable we'll be using to keep the option for the menu the user especifies
        System.out.println("Welcome to the menu!");
        System.out.println("Type 1 to check your acount balance.");
        System.out.println("Type 2 to deposit funds.");
        System.out.println("Type 3 to transfer funds.");
        System.out.println("Type 4 to leave the program.");
        menu = sc.nextInt();
        while(menu != 4){
            switch(menu){
                case 1:
                    System.out.println("Your current balance is $"+ balance +". ");
                    break;

                case 2:

                    break;
                case 3:

                    break;
            }
            menu = sc.nextInt();

        }




    }
}