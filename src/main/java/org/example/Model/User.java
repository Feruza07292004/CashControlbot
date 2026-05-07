package org.example.Model;

public class User {

    private int id;
    private long telegramId;
    private int salary;


    public User() {
    }


    public User(int id, long telegramId, int salary) {
        this.id = id;
        this.telegramId = telegramId;
        this.salary = salary;
    }


    public User(long telegramId, int salary) {
        this.telegramId = telegramId;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public long getTelegramId() {
        return telegramId;
    }

    public void setTelegramId(long telegramId) {
        this.telegramId = telegramId;
    }


    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", telegramId=" + telegramId +
                ", salary=" + salary +
                '}';
    }
}