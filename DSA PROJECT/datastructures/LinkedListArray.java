package datastructures;

public class LinkedListArray {

    int[] data = new int[50];
    int[] next = new int[50];

    int head = -1;
    int free = 0;

    public LinkedListArray() {

        for (int i = 0; i < next.length - 1; i++) {
            next[i] = i + 1;
        }

        next[next.length - 1] = -1;
    }

    public void insert(int value) {

        if (free == -1) {
            System.out.println("List Full");
            return;
        }

        int newNode = free;
        free = next[free];

        data[newNode] = value;

        next[newNode] = head;
        head = newNode;
    }

    public void display() {

        int temp = head;

        while (temp != -1) {

            System.out.println(data[temp]);

            temp = next[temp];
        }
    }
}