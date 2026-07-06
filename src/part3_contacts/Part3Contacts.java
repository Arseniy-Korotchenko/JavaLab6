package part3_contacts;

import java.util.Scanner;

/**
 * Part 3. Contacts Database
 *
 * Contacts are stored in a String array.
 * contactCount tracks how many slots are actually used.
 */
public class Part3Contacts {

    static final int MAX = 100;          // max number of contacts
    static String[]  contacts  = new String[MAX];
    static int       contactCount = 0;   // how many are stored right now

    // ================================================
    // I/O helpers
    // ================================================

    static void print(String msg) {
        System.out.println(msg);
    }

    static String ask(String prompt, Scanner sc) {
        System.out.print(prompt + " ");
        return sc.nextLine().trim();
    }

    // ================================================
    // Menu
    // ================================================
    static void showMenu() {
        print("\n==========================================");
        print("         CONTACTS DATABASE               ");
        print("  Contacts stored: " + contactCount);
        print("==========================================");
        print("  1 -- Add contact(s)");
        print("  2 -- Show all contacts");
        print("  3 -- Search contacts");
        print("  4 -- Edit contact");
        print("  5 -- Delete contact");
        print("  6 -- Delete all contacts");
        print("  7 -- Add sample contacts");
        print("  0 -- Exit");
        print("==========================================");
    }

    // ================================================
    // 1. Add contacts -- one line at a time until empty line or "x"
    // ================================================
    static void addContacts(Scanner sc) {
        print("\n-- Add Contacts --");
        print("Suggested format:  Name | Phone | Email");
        print("Type 'x' or leave blank to stop.\n");

        while (contactCount < MAX) {
            String line = ask(">", sc);
            if (line.isEmpty() || line.equalsIgnoreCase("x")) break;
            contacts[contactCount] = line;
            contactCount++;
            print("  Saved as contact #" + contactCount + ".");
        }

        if (contactCount >= MAX) {
            print("Contact list is full (" + MAX + " max).");
        }
    }

    // ================================================
    // 2. Show all contacts
    // ================================================
    static void showContacts() {
        print("\n-- All Contacts (" + contactCount + " total) --");

        if (contactCount == 0) {
            print("  No contacts yet. Try option 7 to add samples.");
            return;
        }

        for (int i = 0; i < contactCount; i++) {
            boolean isDeleted = contacts[i] == null
                    || contacts[i].equals("DELETED")
                    || contacts[i].isEmpty();

            if (isDeleted) {
                System.out.printf("  [%2d]  (deleted)%n", i + 1);
            } else {
                System.out.printf("  [%2d]  %s%n", i + 1, contacts[i]);
            }
        }
    }

    // ================================================
    // 3. Search -- uses String.contains()
    // ================================================
    static void searchContacts(Scanner sc) {
        print("\n-- Search Contacts --");
        String query = ask("Search phrase:", sc);
        int found = 0;

        for (int i = 0; i < contactCount; i++) {
            if (contacts[i] != null
                    && !contacts[i].equals("DELETED")
                    && contacts[i].toLowerCase().contains(query.toLowerCase())) {
                System.out.printf("  [%2d]  %s%n", i + 1, contacts[i]);
                found++;
            }
        }

        if (found == 0) {
            print("  Nothing found for \"" + query + "\".");
        } else {
            print("  Found " + found + " match(es).");
        }
    }

    // ================================================
    // 4. Edit contact
    // ================================================
    static void editContact(Scanner sc) {
        print("\n-- Edit Contact --");

        if (contactCount == 0) { print("  No contacts to edit."); return; }
        showContacts();

        String numStr = ask("Contact number to edit:", sc);
        int idx = Integer.parseInt(numStr) - 1; // user sees 1-based, array is 0-based

        if (idx < 0 || idx >= contactCount) {
            print("  Invalid number."); return;
        }

        print("  Current: " + contacts[idx]);
        contacts[idx] = ask("  New value:", sc);
        print("  Contact #" + (idx + 1) + " updated.");
    }

    // ================================================
    // 5. Delete contact -- marks slot as "DELETED"
    // ================================================
    static void deleteContact(Scanner sc) {
        print("\n-- Delete Contact --");

        if (contactCount == 0) { print("  No contacts to delete."); return; }
        showContacts();

        String numStr = ask("Contact number to delete:", sc);
        int idx = Integer.parseInt(numStr) - 1;

        if (idx < 0 || idx >= contactCount) {
            print("  Invalid number."); return;
        }

        print("  Deleting: " + contacts[idx]);
        contacts[idx] = "DELETED"; // physically stays in array, marked as deleted
        print("  Contact #" + (idx + 1) + " marked as deleted.");
    }

    // ================================================
    // 6. Delete all -- sets all slots to empty string
    // ================================================
    static void deleteAll(Scanner sc) {
        String confirm = ask("Delete ALL contacts? (Y/N):", sc);
        if (!confirm.equalsIgnoreCase("y")) {
            print("  Cancelled."); return;
        }
        for (int i = 0; i < contactCount; i++) {
            contacts[i] = "";
        }
        contactCount = 0;
        print("  All contacts deleted.");
    }

    // ================================================
    // 7. Add sample contacts -- for quick testing
    // ================================================
    static void addSamples() {
        String[] samples = {
                "Alice Johnson    | +380501234567 | alice@email.com",
                "Bob Smith        | +380671234568 | bob@email.com",
                "Carol Williams   | +380931234569 | carol@email.com",
                "David Brown      | +380661234570 | david@email.com",
                "Eva Davis        | +380991234571 | eva@email.com"
        };

        for (String s : samples) {
            if (contactCount < MAX) {
                contacts[contactCount] = s;
                contactCount++;
            }
        }
        print("  " + samples.length + " sample contacts added.");
    }

    // ================================================
    // main -- menu loop
    // ================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        print("Welcome to Contacts Database!");

        boolean running = true;
        while (running) {
            showMenu();
            String choice = ask("Choose option:", sc);

            switch (choice) {
                case "1": addContacts(sc);   break;
                case "2": showContacts();    break;
                case "3": searchContacts(sc); break;
                case "4": editContact(sc);   break;
                case "5": deleteContact(sc); break;
                case "6": deleteAll(sc);     break;
                case "7": addSamples();      break;
                case "0": running = false;   break;
                default:  print("  Please type a number from the menu.");
            }
        }

        print("\nGoodbye!");
        sc.close();
    }
}