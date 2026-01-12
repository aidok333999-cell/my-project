package a2;

import java.util.InputMismatchException;
import java.util.Scanner;

import a2.interfaces.ILearnable;
import a2.interfaces.IWorkable;
import a2.models.Employee;
import a2.models.Human;
import a2.models.Student;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age;
        try {
            System.out.print("Enter student age: ");
            age = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Error");
            sc.nextLine();
            age = 0;
        }

        float grade;
        try {
            System.out.print("Enter grade: ");
            String gradeStr = sc.nextLine();
            grade = Float.parseFloat(gradeStr);
            if (grade < 0 || grade > 4.0f) {
                throw new IllegalArgumentException("Grade must be between 0 and 4.0");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error");
            grade = 0f;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            grade = 0f;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalStateException("Name cannot be empty");
            }
            String test = null;
            System.out.println(test.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException example.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            name = "Unknown";
        }

        System.out.print("Married (true/false): ");
        boolean married = Boolean.parseBoolean(sc.nextLine());

        System.out.print("Enter university: ");
        String university = sc.nextLine();

        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine();

        Employee employee = new Employee("Amir", 22, true, "Google", 5000.5f);
        Student student = new Student(name, age, married, university, grade, studentId);

        Human humanRef1 = employee;
        Human humanRef2 = student;

        ILearnable learnRef1 = employee;
        ILearnable learnRef2 = student;
        IWorkable workRef = employee;

        humanRef1.sayHello();
        humanRef1.activity();

        humanRef2.sayHello();
        humanRef2.activity();

        workRef.work();
        System.out.println(workRef.getWorkInfo());

        learnRef1.study();
        System.out.println(learnRef1.getLearningInfo());

        learnRef2.study();
        System.out.println(learnRef2.getLearningInfo());

        student.showStudentId();

        System.out.println(employee.toString());
        System.out.println(student.toString());

    }
}
