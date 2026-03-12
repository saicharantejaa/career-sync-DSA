package models;

public class Job {

    public int id;
    public String title;
    public String company;
    public int salary;

    public Job(int id, String title, String company, int salary) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.salary = salary;
    }

    public void display() {
        System.out.println(id + " | " + title + " | " + company + " | " + salary);
    }
}