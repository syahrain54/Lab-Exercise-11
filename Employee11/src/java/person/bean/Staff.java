package person.bean;

import java.io.Serializable;

public class Staff implements Serializable {
    private int id;
    private String name;
    private int salary;
    private String designation;

    // Default constructor
    public Staff() {
    }

    // Parameterized constructor
    public Staff(String name, int salary, String designation) {
        this.name = name;
        this.salary = salary;
        this.designation = designation;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}