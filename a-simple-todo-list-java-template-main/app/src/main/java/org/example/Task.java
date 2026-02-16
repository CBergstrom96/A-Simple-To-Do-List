package org.example;

public class Task {
    private String location;
    private int month;
    private int day;
    private String nickname;
    private int iD;

    private boolean isComplete = false;

    Task(int iD, String location, int month, int day, String nickname) {
        this.iD = iD;
        this.location = location;
        this.month = month;
        this.day = day;
        this.nickname = nickname;
    }

    public void taskCompleted() {
        this.isComplete = true;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public String getNickname() {
        return nickname;
    }

    public String getLocation() {
        return location;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public int getID() {
        return iD;
    }
}
