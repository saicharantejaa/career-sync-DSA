package datastructures;

import models.Job;

public class HeapArray {

    Job[] heap = new Job[50];
    int size = 0;

    public void insert(Job job) {

        heap[size] = job;

        int i = size;

        while (i > 0 && heap[(i - 1) / 2].salary < heap[i].salary) {

            Job temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;

            i = (i - 1) / 2;
        }

        size++;
    }

    public void display() {

        for (int i = 0; i < size; i++) {
            heap[i].display();
        }
    }
}