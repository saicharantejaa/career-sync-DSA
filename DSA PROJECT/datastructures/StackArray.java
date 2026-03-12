package datastructures;

import models.Job;

public class StackArray {

    Job[] stack = new Job[50];
    int top = -1;

    public void push(Job job) {

        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        stack[++top] = job;
    }

    public void pop() {

        if (top == -1) {
            System.out.println("Stack Empty");
            return;
        }

        System.out.println("Removed:");
        stack[top--].display();
    }

    public void display() {

        for (int i = top; i >= 0; i--) {
            stack[i].display();
        }
    }
}