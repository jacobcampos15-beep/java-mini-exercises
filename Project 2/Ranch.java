import java.util.Scanner;

public class Ranch {

    public static final Scanner gSCANNER = new Scanner(System.in);
    public static final int gMAX_BARNS = 15;
    public static final int gMAX_OCCUPANCY = 50;

    public static int[] gBarns = new int[gMAX_BARNS];
    public static int gBarnNum = 0;

    public static void main(String[] args) {

        System.out.println("Fall 2025 - UTSA - CS1083 - Section 002 - Project 2 - Ranch - written by JACOB CAMPOS");

        String initPrompt =
                "Enter initial number of barns in the database (0 to " + gMAX_BARNS + "): ";
        gBarnNum = getValidVal(gMAX_BARNS, initPrompt);


        int choice;

        final int EXIT_OPTION = 6;

        do {
            String menu =
                    "\nMain Menu\n" +
                            "0. Empty barn\n" +
                            "1. Add/Remove cattle\n" +
                            "2. List barns occupancy\n" +
                            "3. Add new barn\n" +
                            "4. Report\n" +
                            "5. Transfer cattle\n" +
                            "6. Exit\n" +
                            "Enter your choice (0-" + EXIT_OPTION + "): ";

            choice = getValidVal(EXIT_OPTION, menu);

            switch (choice) {
                case 0:
                    emptyBarn();
                    break;
                case 1:
                    addRemoveCattle();
                    break;
                case 2:
                    listBarns();
                    break;
                case 3:
                    addNewBarn();
                    break;
                case 4:
                    report();
                    break;
                case 5:
                    transferCattle();
                    break;
                case 6:
                    System.out.println("Thank you for using the Ranch program. Goodbye.");
                    break;
                default:
                    System.out.println("ERROR: Invalid choice.");
                    break;
            }

        } while (choice != EXIT_OPTION);
    }


    public static int getValidVal(int maximum, String choices) {
        int value;
        while (true) {
            System.out.print(choices);
            if (gSCANNER.hasNextInt()) {
                value = gSCANNER.nextInt();
                if (value >= 0 && value <= maximum) {
                    return value;
                } else {
                    System.out.println("ERROR: value must be between 0 and " + maximum + ". Try again.");
                }
            } else {
                String junk = gSCANNER.next();
                System.out.println("ERROR: invalid input '" + junk + "'. Enter an integer between 0 and " + maximum + ".");
            }
        }
    }

    public static void emptyBarn() {
        if (gBarnNum == 0) {
            System.out.println("There are no barns in the database.");
            return;
        }

        String prompt = "Enter index of barn to empty (0-" + (gBarnNum - 1) + "): ";
        int index = getValidVal(gBarnNum - 1, prompt);

        gBarns[index] = 0;
        System.out.println("Barn at index " + index + " has been emptied. Current occupancy: 0");
    }


    public static void addRemoveCattle() {
        if (gBarnNum == 0) {
            System.out.println("There are no barns in the database.");
            return;
        }

        String indexPrompt = "Enter barn index (0-" + (gBarnNum - 1) + "): ";
        int index = getValidVal(gBarnNum - 1, indexPrompt);

        String qtyPrompt = "Enter cattle quantity (0-" + gMAX_OCCUPANCY + "): ";
        int quantity = getValidVal(gMAX_OCCUPANCY, qtyPrompt);

        char addFlag = getAddFlag();

        if (addFlag == 'Y') {
            gBarns[index] += quantity;
            System.out.println("Added " + quantity + " cattle to barn " + index +
                    ". New occupancy: " + gBarns[index]);
        } else {
            while (quantity > gBarns[index]) {
                System.out.println("ERROR, you can’t remove more cattle than the ones at barn at index " + index + ". Try again");
                System.out.println("The current occupancy at that barn is: " + gBarns[index]);
                // Re-enter quantity
                quantity = getValidVal(gMAX_OCCUPANCY,
                        "Enter new cattle quantity to remove (0-" + gMAX_OCCUPANCY + "): ");
            }
            gBarns[index] -= quantity;
            System.out.println("Removed " + quantity + " cattle from barn " + index +
                    ". New occupancy: " + gBarns[index]);
        }
    }

    private static char getAddFlag() {
        while (true) {
            System.out.print("Do you want to add cattle? Enter 'Y' to add or 'N' to remove: ");
            String token = gSCANNER.next();
            if (token.length() > 0) {
                char c = Character.toUpperCase(token.charAt(0));
                if (c == 'Y' || c == 'N') {
                    return c;
                }
            }
            System.out.println("ERROR: value must be 'Y' or 'N'. Try again.");
        }
    }

    public static void listBarns() {
        System.out.println("List of barns occupancy:");
        if (gBarnNum == 0) {
            System.out.println("No barns in the database.");
            return;
        }

        for (int i = 0; i < gBarnNum; i++) {
            System.out.println("Barn[" + i + "] = " + gBarns[i] + " cattle");
        }
    }

    public static void report() {
        System.out.println("Occupancy Classification Summary:");

        int under = getBarnsByOccupancy(0);
        int exact = getBarnsByOccupancy(1);
        int over  = getBarnsByOccupancy(2);

        System.out.println("Code 0 - Under capacity (< " + gMAX_OCCUPANCY + "): " + under + " barns");
        System.out.println("Code 1 - Exact capacity (= " + gMAX_OCCUPANCY + "): " + exact + " barns");
        System.out.println("Code 2 - Over capacity (> " + gMAX_OCCUPANCY + "): " + over + " barns");
    }


    public static int getBarnsByOccupancy(int code) {
        int count = 0;
        for (int i = 0; i < gBarnNum; i++) {
            int occ = gBarns[i];
            if (code == 0 && occ < gMAX_OCCUPANCY) {
                count++;
            } else if (code == 1 && occ == gMAX_OCCUPANCY) {
                count++;
            } else if (code == 2 && occ > gMAX_OCCUPANCY) {
                count++;
            }
        }
        return count;
    }

    public static void addNewBarn() {
        if (gBarnNum >= gMAX_BARNS) {
            System.out.println("The database is full, no more barns can be added");
            return;
        }

        gBarns[gBarnNum] = 0;
        gBarnNum++;
        System.out.println("New barn added at index " + (gBarnNum - 1) + " with occupancy 0.");
        System.out.println("Total barns in database: " + gBarnNum);
    }

    public static void transferCattle() {
        if (gBarnNum < 2) {
            System.out.println("Not enough barns to transfer cattle (need at least 2).");
            return;
        }

        String fromPrompt = "Enter source barn index (0-" + (gBarnNum - 1) + "): ";
        int idxFrom = getValidVal(gBarnNum - 1, fromPrompt);

        if (gBarns[idxFrom] == 0) {
            System.out.println("Barn " + idxFrom + " has zero occupancy; no cattle to transfer.");
            return;
        }

        int maxTransfer = gBarns[idxFrom];
        String qtyPrompt = "Enter cattle quantity to transfer (1-" + maxTransfer + "): ";
        int quantity;
        while (true) {
            quantity = getValidVal(maxTransfer, qtyPrompt);
            if (quantity > 0 && quantity <= maxTransfer) {
                break;
            } else {
                System.out.println("ERROR: quantity must be between 1 and " + maxTransfer + ".");
            }
        }

        int idxTo;
        while (true) {
            String toPrompt = "Enter destination barn index (0-" + (gBarnNum - 1) + "), different from " + idxFrom + ": ";
            idxTo = getValidVal(gBarnNum - 1, toPrompt);
            if (idxTo != idxFrom) {
                break;
            }
            System.out.println("ERROR: destination barn must be different from source barn. Try again.");
        }

        gBarns[idxFrom] -= quantity;
        gBarns[idxTo] += quantity;

        System.out.println("Transferred " + quantity + " cattle from barn " + idxFrom + " to barn " + idxTo + ".");
        System.out.println("New occupancy - Barn " + idxFrom + ": " + gBarns[idxFrom] +
                ", Barn " + idxTo + ": " + gBarns[idxTo]);
    }
}
