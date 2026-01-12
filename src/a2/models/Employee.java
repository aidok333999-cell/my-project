package a2.models;

import a2.interfaces.ILearnable;
import a2.interfaces.IWorkable;

public class Employee extends Human implements IWorkable, ILearnable {

    private String company;
    private float salary;

    public static String department = "General";

    public Employee(String name, int age, boolean married, String company, float salary) {
        super(name, age, married);
        this.company = company;
        this.salary = salary;
    }

    @Override
    public void activity() {
        System.out.println(getName() + " works at " + company);
    }

    @Override
    public void work() {
        System.out.println(getName() + " is working now.");
    }

    @Override
    public String getWorkInfo() {
        return "Company: " + company + ", Salary: " + salary;
    }

    @Override
    public void study() {
        System.out.println(getName() + " is learning new skills.");
    }

    @Override
    public String getLearningInfo() {
        return "Learning type: professional development";
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", married=" + isMarried() +
                ", company='" + company + '\'' +
                ", salary=" + salary +
                '}';
    }
}
