import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        List<Task> tasks = new ArrayList<>();

        do {
            System.out.println("+---------------+");
            System.out.println("| 1 - Add       |");
            System.out.println("| 2 - Remove    |");
            System.out.println("|               |");
            System.out.println("|               |");
            System.out.println("| 0 - exit      |");
            int option = scan.nextInt();

            switch (option) {
                case 1:
                    break;
                case 2:
                    break;
                case 0:
                    System.out.println("Bye");
                    System.exit(1);
                default:
                    System.out.println("Invalid option");
            }

        } while (option != 0);

    }
}
