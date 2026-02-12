import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    static Scanner input = new Scanner(System.in);


    static ArrayList<String> myTasks = new ArrayList<>();

    public static void main(String[] args) {

        int selection = displayMenu();

        while (selection > -1) {

            if (selection == 1) {
                //insert task
                addTask();

            } else if (selection == 2) {
                removeTask();
                //remove
            } else if (selection == 3) {
                updateTask();
                // update task
            } else if (selection == 4) {
                System.out.println("Here is all your tasks;");
                System.out.println(myTasks);
                //list all tasks
            } else if (selection == 0) {
                System.out.println("See your next time!");
                exit(0);
                // exit
            } else
                System.out.println("Please enter a number from 0-4");

            selection = displayMenu();
        }

    }

    static int displayMenu() {
        System.out.println("""
                Please choose an option:
                (1) Add a task.
                (2) Remove a task.
                (3) Update a task.
                (4) List all tasks.
                (0) Exit.
                """);
        int menuSelection = input.nextInt();
        input.nextLine();
        //functions
        return menuSelection;

    }

    static void addTask() {
        System.out.println("What task do you want to add?");
        String item = input.nextLine();
        myTasks.add(item);

    }

    static void updateTask() {
        System.out.println("What numbered task would you like to update? (Enter numbers starting from 0)");
        int num = input.nextInt();
        input.nextLine();
        System.out.println("What do you want to replace the task with?");
        String item = input.nextLine();
        myTasks.set(num, item);
    }

    static <Int> void removeTask() {
        System.out.println("What numbered task would you like to remove?");
        int item = input.nextInt();
        myTasks.remove(item);
    }

}


