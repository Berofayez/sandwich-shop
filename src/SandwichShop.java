import java.util.Scanner;

public class SandwichShop {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Abeer Sandwich");

        System.out.println("what is the size you want?");
        System.out.println("1: for regular");
        System.out.println("2: for large");

        int sandwichSize = scanner.nextInt();

        if(sandwichSize != 1 && sandwichSize != 2){
            System.out.println("you enter the wrong size. Try again");
            System.out.println("1: for regular");
            System.out.println("2: for large");

            sandwichSize = scanner.nextInt();

        }
        scanner.nextLine();

        double price = 0.0;
        if(sandwichSize == 1){
            price = 5.45;
        }else if(sandwichSize == 2){
            price = 8.95;
        }

        System.out.println("Do you want your sandwich to be loaded: yes/no");
        String sandwichIsLoaded = scanner.nextLine();

        if(sandwichIsLoaded.equalsIgnoreCase("yes")){
            if(sandwichSize == 1){
                price += 1;
            }else if(sandwichSize == 2){
                price += 1.75;
            }
        }


        System.out.println("How old are you?");
        int age = scanner.nextInt();

        float discount = 0;
        if(age <= 17){
            discount = 0.1f;
        } else if (age >= 65) {
            discount = .2f;

        }

        double finalPrice = price - price * discount;

        System.out.println("here is what you need to pay:" + finalPrice);

    }
}
