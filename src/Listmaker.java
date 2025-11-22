import java.util.ArrayList;
import java.util.Scanner;

public class Listmaker {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        System.out.println("Welcome to ListMaker!");

        // Main menu loop
        do {
            displayList(list);

            String choice = SafeInput.getRegExString(
                    in,
                    "Enter choice [A/D/I/P/Q]",
                    "[AaDdIiPpQq]"
            );

            switch (choice.toUpperCase()) {
                case "A":
                    addItem(list, in);
                    break;
                case "D":
                    deleteItem(list, in);
                    break;
                case "I":
                    insertItem(list, in);
                    break;
                case "P":
                    printList(list);
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?"))
                        done = true;
                    break;
            }

        } while (!done);

        System.out.println("Exiting ListMaker... Goodbye!");
    }

    // Add item to end of list
    private static void addItem(ArrayList<String> list, Scanner in) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
        System.out.println("Item added.");
    }

    // Delete an item using its number
    private static void deleteItem(ArrayList<String> list, Scanner in) {
        if (list.isEmpty()) {
            System.out.println("List is empty—nothing to delete.");
            return;
        }

        displayNumberedList(list);

        int index = SafeInput.getRangedInt(in,
                "Enter the number of the item to delete",
                1,
                list.size()
        );

        index--;
        list.remove(index);

        System.out.println("Item deleted.");
    }

    // Insert an item at a chosen position
    private static void insertItem(ArrayList<String> list, Scanner in) {
        if (list.isEmpty()) {
            System.out.println("List is empty — inserting as first item.");
            String firstItem = SafeInput.getNonZeroLenString(in, "Enter item to insert");
            list.add(firstItem);
            return;
        }

        displayNumberedList(list);

        int index = SafeInput.getRangedInt(in,
                "Enter the location number to insert BEFORE",
                1,
                list.size() + 1
        );

        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        list.add(index - 1, item);

        System.out.println("Item inserted.");
    }

    // Display the list contents cleanly
    private static void printList(ArrayList<String> list) {
        System.out.println("\n----- LIST CONTENTS -----");

        if (list.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ": " + list.get(i));
            }
        }

        System.out.println("-------------------------\n");
    }

    // Show the list along with menu options
    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");

        if (list.isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ": " + list.get(i));
            }
        }

        System.out.println("\nMenu Options:");
        System.out.println("A – Add Item");
        System.out.println("D – Delete Item");
        System.out.println("I – Insert Item");
        System.out.println("P – Print List");
        System.out.println("Q – Quit");
    }

    // Display numbered list for delete/insert
    private static void displayNumberedList(ArrayList<String> list) {
        System.out.println("\nNumbered List:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ": " + list.get(i));
        }
    }
}