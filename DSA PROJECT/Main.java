import java.util.Scanner;

import models.Job;
import datastructures.*;
import algorithms.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        JobArray jobArray = new JobArray();
        StackArray stack = new StackArray();
        QueueArray queue = new QueueArray();
        LinkedListArray list = new LinkedListArray();
        HashTableArray hash = new HashTableArray();
        HeapArray heap = new HeapArray();

        int choice;

        do {

            System.out.println("\n=== Career Sync Menu ===");

            System.out.println("1 Add Job");
            System.out.println("2 View Jobs");
            System.out.println("3 Search Job");
            System.out.println("4 Sort Jobs");
            System.out.println("5 Apply Job");
            System.out.println("6 Process Application");
            System.out.println("7 Top Salary Jobs");
            System.out.println("8 Recently Viewed");
            System.out.println("0 Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Company: ");
                    String company = sc.nextLine();

                    System.out.print("Salary: ");
                    int salary = sc.nextInt();

                    Job job = new Job(id, title, company, salary);

                    jobArray.addJob(job);
                    hash.insert(job);
                    heap.insert(job);

                    break;

                case 2:
                    jobArray.displayJobs();
                    break;

                case 3:

                    sc.nextLine();
                    System.out.print("Keyword: ");
                    String key = sc.nextLine();

                    SearchJobs.linearSearch(jobArray.jobs, jobArray.size, key);

                    break;

                case 4:

                    SortJobs.bubbleSort(jobArray.jobs, jobArray.size);
                    System.out.println("Jobs Sorted");

                    break;

                case 5:

                    System.out.print("Enter Job ID: ");
                    int jobId = sc.nextInt();

                    queue.enqueue(jobId);
                    list.insert(jobId);

                    break;

                case 6:
                    queue.dequeue();
                    break;

                case 7:
                    heap.display();
                    break;

                case 8:
                    stack.display();
                    break;
            }

        } while (choice != 0);
    }
}