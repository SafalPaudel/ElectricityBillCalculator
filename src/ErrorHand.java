import java.util.InputMismatchException;
import java.util.Scanner;

public class ErrorHand {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        while(true) {
            try {
                System.out.println("Enter your age?");
                int age = Integer.parseInt(scanner.nextLine());
                System.out.println("Age:" + age);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Enter the digit only!");

            }
        }
    }
}
