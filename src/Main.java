import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        boolean state = false;

        while(!state)
        {
            displayList(list);
            displayMenu();

            String choice = SafeInput.getRegExString(scanner, "Choose an option", "[AaDdIiPpQq]");

            switch(choice.toUpperCase())
            {
                case "A":
                    addItem(scanner, list);
                    break;

                case "D":
                    deleteItem(scanner, list);
                    break;

                case "I":
                    insertItem(scanner, list);
                    break;

                case "P":
                    printList(list);
                    break;

                case "Q":
                    state = quitProgram(scanner);
                    break;
            }
        }

        System.out.println("Program ended.");
    }

    private static void displayMenu()
    {
        System.out.println("Menu Options");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");
    }

    private static void displayList(ArrayList<String> list)
    {
        System.out.println("Current List is:");

        if(list.size() == 0)
        {
            System.out.println("The list is empty");
        }
        else
        {
            for(int i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println();
    }

    private static void addItem(Scanner in, ArrayList<String> list)
    {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add");
        list.add(item);
        System.out.println("Item added.");
    }

    private static void deleteItem(Scanner in, ArrayList<String> list)
    {
        if(list.size() == 0)
        {
            System.out.println("The list is empty. Nothing to delete.\n");
            return;
        }

        displayList(list);
        int itemNum = SafeInput.getRangedInt(in, "Enter the item number to delete", 1, list.size());
        list.remove(itemNum - 1);
        System.out.println("Item deleted.\n");
    }

    private static void insertItem(Scanner scanner, ArrayList<String> list)
    {
        int position;

        if(list.size() == 0)
        {
            position = 1;
        }
        else
        {
            position = SafeInput.getRangedInt(scanner, "Enter the position to insert the item", 1, list.size() + 1);
        }

        String item = SafeInput.getNonZeroLenString(scanner, "Enter the item to insert");
        list.add(position - 1, item);
        System.out.println("Item inserted.\n");
    }

    private static void printList(ArrayList<String> list)
    {
        System.out.println("Printed List:");

        if(list.size() == 0)
        {
            System.out.println("The list is empty");
        }
        else
        {
            for(int i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println();
    }

    private static boolean quitProgram(Scanner in)
    {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}
