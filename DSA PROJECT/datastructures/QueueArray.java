package datastructures;

public class QueueArray {

    int[] queue = new int[50];

    int front = 0;
    int rear = -1;

    public void enqueue(int jobId) {

        if (rear == queue.length - 1) {
            System.out.println("Queue Full");
            return;
        }

        queue[++rear] = jobId;
    }

    public void dequeue() {

        if (front > rear) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.println("Processing Job Application: " + queue[front++]);
    }

    public void display() {

        for (int i = front; i <= rear; i++) {
            System.out.println(queue[i]);
        }
    }
}