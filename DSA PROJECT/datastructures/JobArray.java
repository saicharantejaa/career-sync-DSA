package datastructures;

import models.Job;

public class JobArray {

    public Job[] jobs = new Job[100];
    public int size = 0;

    public void addJob(Job job) {

        if (size == jobs.length) {
            System.out.println("Storage Full");
            return;
        }

        jobs[size++] = job;
    }

    public void displayJobs() {

        for (int i = 0; i < size; i++) {
            jobs[i].display();
        }
    }
}