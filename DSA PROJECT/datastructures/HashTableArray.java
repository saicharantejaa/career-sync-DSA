package datastructures;

import models.Job;

public class HashTableArray {

    Job[] table = new Job[50];

    public int hash(int id) {
        return id % table.length;
    }

    public void insert(Job job) {

        int index = hash(job.id);

        while (table[index] != null) {
            index = (index + 1) % table.length;
        }

        table[index] = job;
    }

    public Job search(int id) {

        int index = hash(id);

        while (table[index] != null) {

            if (table[index].id == id)
                return table[index];

            index = (index + 1) % table.length;
        }

        return null;
    }
}