package a2.models;

import a2.interfaces.ILearnable;

public final class Student extends Human implements ILearnable {

    private String university;
    private float grade;
    private final String studentId;

    public Student(String name, int age, boolean married, String university, float grade, String studentId) {
        super(name, age, married);
        this.university = university;
        this.grade = grade;
        this.studentId = studentId;
    }

    @Override
    public void activity() {
        System.out.println(getName() + " studies at " + university);
    }

    @Override
    public void study() {
        System.out.println(getName() + "is studying now.");
    }

    @Override
    public String getLearningInfo() {
        return "University: " + university + ", Grade: " + grade;
    }

    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public float getGrade() {
        return grade;
    }

    public void setGrade(float grade) {
        this.grade = grade;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", married=" + isMarried() +
                ", university='" + university + '\'' +
                ", grade=" + grade +
                ", studentId='" + studentId + '\'' +
                '}';
    }
}
