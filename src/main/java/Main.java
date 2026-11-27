import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int option;
        Task t;

        do {
            System.out.println("┌─────────────────────┐");
            System.out.println("│ 1 - Add             │");
            System.out.println("│ 2 - Mark as Done    │");
            System.out.println("│ 3 - List            │");
            System.out.println("│ 4 - Remove          │");
            System.out.println("│                     │");
            System.out.println("│ 0 - exit            │");
            System.out.println("└─────────────────────┘\n");
            System.out.print("> ");
            option = scan.nextInt();
            scan.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Name: ");
                    String nameInp = scan.nextLine();

                    System.out.print("Text: ");
                    String textInp = scan.nextLine();

                    Task.add(nameInp, textInp);
                    break;
                case 2:
                    System.out.print("Id: ");
                    int doneId = scan.nextInt() + 1;
                    scan.nextLine();

                    Task.markAsDone(doneId);
                    break;
                case 3:
                    for (Task task : Repository.findAll()) {
                        System.out.println(task.getId() + " " + task);
                    }

                    break;
                case 4:
                    System.out.print("Id: ");
                    int idForRemove = scan.nextInt() + 1;
                    scan.nextLine();

                    Task.remove(idForRemove);
                    break;
                case 0:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Invalid option");
            }

        } while (option != 0);

        scan.close();

    }
}
