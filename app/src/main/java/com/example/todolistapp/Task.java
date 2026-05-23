package com.example.todolistapp;

import java.util.Date;

public class Task {

    int userId;
    String task, category;
    String deadline;

    public Task(int userId, String task, String category, String deadline)
    {
        this.userId=userId;
        this.task=task;
        this.category=category;
        this.deadline=deadline;
    }
}
