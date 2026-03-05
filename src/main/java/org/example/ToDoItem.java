package org.example;

public class ToDoItem {
    private String description;
    public boolean isDone;

    // Constructor
    public ToDoItem(String description) {
        this.description = description;
        this.isDone = false;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Setter for description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for isDone
    public boolean getIsDone() {
        return isDone;
    }

    // Setter for isDone
    public void setIsDone(boolean isDone) {
        this.isDone = isDone;
    }
}