import java.util.LinkedList;
import java.util.Stack;
import java.util.Scanner;

public class GameVault {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> history = new LinkedList<>();
        Stack<String> undo = new Stack<>();
        Stack<String> redo = new Stack<>();

        boolean running = true;

        while (running) {

            System.out.println("\n--- GameVault ---");
            System.out.println("1. Add Move");
            System.out.println("2. Display History");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. Search");
            System.out.println("6. Clear History");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.print("Enter move: ");
                    String move = sc.nextLine().trim();

                    if (move.isEmpty()) {
                        System.out.println("Move cannot be empty.");
                    } else {
                        history.add(move);
                        undo.push(move);
                        redo.clear();

                        System.out.println("Move added.");
                    }
                    break;

                case "2":
                    if (history.isEmpty()) {
                        System.out.println("History is empty.");
                    } else {
                        System.out.println("Move history:");

                        for (int i = 0; i < history.size(); i++) {
                            System.out.println(
                                (i + 1) + ". " + history.get(i)
                            );
                        }
                    }
                    break;

                case "3":
                    if (undo.isEmpty()) {
                        System.out.println("Nothing to undo.");
                    } else {
                        String last = undo.pop();
                        redo.push(last);

                        System.out.println("Undone: " + last);
                    }
                    break;

                case "4":
                    if (redo.isEmpty()) {
                        System.out.println("Nothing to redo.");
                    } else {
                        String restored = redo.pop();
                        undo.push(restored);

                        System.out.println("Redone: " + restored);
                    }
                    break;

                case "5":
                    System.out.print("Search text: ");
                    String query = sc.nextLine().toLowerCase();

                    boolean found = false;

                    for (String item : history) {
                        if (item.toLowerCase().contains(query)) {
                            System.out.println("Found: " + item);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No matching move found.");
                    }
                    break;

                case "6":
                    history.clear();
                    undo.clear();
                    redo.clear();

                    System.out.println("History cleared.");
                    break;

                case "0":
                    running = false;
                    System.out.println("Goodbye.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}

