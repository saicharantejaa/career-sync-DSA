package algorithms;

import models.Job;

public class SearchJobs {

    public static void linearSearch(Job[] jobs, int size, String keyword) {

        for (int i = 0; i < size; i++) {

            if (jobs[i].title.toLowerCase().contains(keyword.toLowerCase())) {
                jobs[i].display();
            }
        }
    }
}