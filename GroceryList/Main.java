
import java.util.Scanner;

public class Main {

    // Maximum list size
    private static final int MAX_SIZE = 50;

    // Parallel arrays
    private static String[] items = new String[MAX_SIZE];
    private static boolean[] checked = new boolean[MAX_SIZE];

    // Logical list size
    private static int count = 0;

    // Scanner for input
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Grocery List Management!");

        while (true) {
            printMenu();
            int choice = getIntInput("Please enter the number of an option above: ");

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    checkOffItem();
                    break;
                case 4:
                    printList();
                    break;
                case 5:
                    exitProgram();
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ===== MENU =====
    private static void printMenu() {
        System.out.println("\n1. Add Item to your Grocery List");
        System.out.println("2. Remove Item from your Grocery List");
        System.out.println("3. \"Check Off\" an Item from your Grocery List");
        System.out.println("4. Display your Grocery List");
        System.out.println("5. Exit\n");
    }

    // ===== OPTION 1: ADD ITEM =====
    private static void addItem() {
        System.out.print("Enter the item name to add: ");
        String item = sc.nextLine().trim();

        int index = findItemIndex(item);
        if (index != -1) {
            System.out.println("Item already exists in the list.");
            return;
        }

        if (count >= MAX_SIZE) {
            System.out.println("List is full. Cannot add more items.");
            return;
        }

        items[count] = item;
        checked[count] = false;
        count++;

        System.out.println("Item \"" + item + "\" added to the list.");
    }

    // ===== OPTION 2: REMOVE ITEM =====
    private static void removeItem() {
        System.out.print("Enter the item name or number to remove: ");
        String input = sc.nextLine().trim();

        int index = -1;

        // Try to parse number
        try {
            int num = Integer.parseInt(input);
            if (num >= 1 && num <= count) {
                index = num - 1;
            }
        } catch (NumberFormatException e) {
            index = findItemIndex(input);
        }

        if (index == -1) {
            System.out.println("Item not found or invalid number.");
            return;
        }

        System.out.println("Removing \"" + items[index] + "\"...");

        // Shift items left
        for (int i = index; i < count - 1; i++) {
            items[i] = items[i + 1];
            checked[i] = checked[i + 1];
        }

        count--;
        System.out.println("Item removed.");
    }

    // ===== OPTION 3: CHECK OFF ITEM =====
    private static void checkOffItem() {
        System.out.print("Enter the item name or number to check off: ");
        String input = sc.nextLine().trim();

        int index = -1;

        // Try to parse number
        try {
            int num = Integer.parseInt(input);
            if (num >= 1 && num <= count) {
                index = num - 1;
            }
        } catch (NumberFormatException e) {
            index = findItemIndex(input);
        }

        if (index == -1) {
            System.out.println("Item not found or invalid number.");
            return;
        }

        checked[index] = true;
        System.out.println("Item \"" + items[index] + "\" checked off.");
    }

    // ===== OPTION 4: PRINT LIST =====
    private static void printList() {
        System.out.println("\nYour Grocery List:");
        if (count == 0) {
            System.out.println("(Empty List)");
            return;
        }

        for (int i = 0; i < count; i++) {
            String symbol = checked[i] ? "x" : "-";
            System.out.println((i + 1) + ". " + symbol + " " + items[i]);
        }
    }

    // ===== OPTION 5: EXIT =====
    private static void exitProgram() {
        System.out.println("\nFinal Grocery List:");
        printList();
        System.out.println("\nGoodbye!");
        System.exit(0);
    }

    // ===== HELPER: FIND ITEM INDEX =====
    private static int findItemIndex(String name) {
        for (int i = 0; i < count; i++) {
            if (items[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    // ===== HELPER: GET INTEGER INPUT =====
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
