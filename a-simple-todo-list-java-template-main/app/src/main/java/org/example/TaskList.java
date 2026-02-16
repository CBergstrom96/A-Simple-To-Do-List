package org.example;
import java.util.ArrayList;

public class TaskList {

    private ArrayList<Task> taskList = new ArrayList<>();
    private int nextID = 1; //Assigns IDs to each element

    public void addToList(String location, int month, int day, String nickname) {
        Task newTask = new Task(nextID, location, month, day, nickname);
        taskList.add(newTask);
        nextID++;
    }

    public void completeTask(int index) {
        if(index >= 0 && index < taskList.size()) {
            taskList.get(index).taskCompleted();
            System.out.println("Task completed!");
        }
    }
    

    public void showIncomplete() {
        if(taskList.isEmpty()) {
            System.out.println("There is nothing on the list!");
        } else {
        System.out.println("Incomplete tasks:");
        for(Task t : taskList) {
            if(t.isComplete() == false) {
                System.out.println("Task ID: [" + t.getID() + "] - " + t.getNickname() + " - at " + t.getLocation() + " on " + t.getMonth() + "/" + t.getDay());
            }
        }
    }
    }

    public void showComplete() {
        if(taskList.isEmpty()) {
            System.out.println("There is nothing on the list!");
        } else { 
        System.out.println("Completed tasks:");
        for(Task t : taskList) {
            if(t.isComplete() == true) {
                System.out.println("Task ID: [" + t.getID() + "] - " + t.getNickname() + " - at " + t.getLocation() + " on " + t.getMonth() + "/" + t.getDay());
            }
        }
    }
    }

    public void showAll() {
        if(taskList.isEmpty()) {
            System.out.println("There is nothing on the list!");
        } else {
        System.out.println("Showing all tasks:");
        for(Task t : taskList) {
            System.out.println("Task ID: [" + t.getID() + "] - " + t.getNickname() + " - at " + t.getLocation() + " on " + t.getMonth() + "/" + t.getDay() + "[" + t.isComplete() + "]");
        }
    }
    }

    public void clear() {
        taskList.clear();
        System.out.println("Task list cleared.");
    }

    public int listSize() {
        return taskList.size();  //I only made this method to make my junit tests work, but I probably could have used this elsewhere in my program had I made it earlier.
    }

    public Task getTask(int index) {
        return taskList.get(index);        //Also made this one just for unit testing
    }
}
