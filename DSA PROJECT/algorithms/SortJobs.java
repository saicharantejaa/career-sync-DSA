package algorithms;

import models.Job;

public class SortJobs {

    public static void bubbleSort(Job[] jobs, int size) {

        for (int i = 0; i < size - 1; i++) {

            for (int j = 0; j < size - i - 1; j++) {

                if (jobs[j].salary > jobs[j + 1].salary) {

                    Job temp = jobs[j];
                    jobs[j] = jobs[j + 1];
                    jobs[j + 1] = temp;
                }
            }
        }
    }
}