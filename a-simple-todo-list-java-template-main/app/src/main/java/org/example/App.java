package org.example;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
    boolean appOn = true;
    String userString;    //Variable for scanner to take strings
    int userInt;          //variable for scanner to take ints
    int switchCase;       //variable for selecting switch statement

    TaskList taskList = new TaskList();

    System.out.println("Welcome to your task manager!");
    System.out.println("Use the number keys to select a function.");
    System.out.println("1 = Create new task");
    System.out.println("2 = Show all tasks");
    System.out.println("3 = Mark a task completed");
    System.out.println("4 = Show completed tasks");
    System.out.println("5 = Show incomplete tasks");
    System.out.println("6 = Clear task list");

    while(appOn) {

      System.out.println("Type 7 to show the switch directory, or if you know it, enter your number now.");
      System.out.print("Your choice: ");

      if(in.hasNextInt()) {
        
        switchCase = in.nextInt();
        in.nextLine();

        switch(switchCase) {
          case 1:
            String location;
            int month = 0;
            int day = 0;
            String nickname;

            System.out.println("Let's create a new task!");
            System.out.print("First, where is the location of your task?: ");
            location = in.nextLine();

            System.out.print("Next, what number month will this task take place?: ");
            boolean monthIsInt = true;
            while(monthIsInt) {         //Loop to verify month is integer
              if(in.hasNextInt()) {
                month = in.nextInt();   //Sets month equal to the verified input
                in.nextLine();
                break;

              } else {
                System.out.print("Must be a number, try again. What number month?: ");
                in.nextLine();
              }
            }

            System.out.print("And the number of the day?: ");
            boolean dayIsInt = true;
            while(dayIsInt) {          //Loop to verify day is integer
              if(in.hasNextInt()) {
                day = in.nextInt();    //Sets day equal to the verified input
                in.nextLine();
                break;

              } else {
                System.out.print("Must be a number, try again. What number day: ");
                in.nextLine();
              }
            }

              System.out.print("Finally, give your task a short nickname to refer to it as. Eg. \"Haircut\" or \"Bowling\": ");
              nickname = in.nextLine();
          
              taskList.addToList(location, month, day, nickname);
              System.out.println("New task called \"" + nickname + "\" created!");
              break;
              
            case 2: 
              taskList.showAll();
              break;

            case 3: 
              System.out.println("Type the ID number for the task you have completed: ");
              taskList.showAll();
              boolean iDIsInt = true;
              while(iDIsInt) {
                if(in.hasNextInt()) {
                  userInt = in.nextInt();
                  taskList.completeTask(userInt-1);
                  in.nextLine();
                  break;

                } else {
                  System.out.print("Invalid task ID. Enter the correct one: ");
                  in.nextLine();
                }
              }
              break;

            case 4:
              taskList.showComplete();
              break;

            case 5:
              taskList.showIncomplete();
              break;

            case 6:
              taskList.clear();
              break;

            case 7:
              System.out.println("Use the number keys to select a function.");
              System.out.println("1 = Create new task");
              System.out.println("2 = Show all tasks");
              System.out.println("3 = Mark a task completed");
              System.out.println("4 = Show completed tasks");
              System.out.println("5 = Show incomplete tasks");
              System.out.println("6 = Clear task list");
              break;





        }

      } else {
        System.out.println("Invalid input. Use the number keys.");
        in.nextLine();
      }

    }
  }
}
