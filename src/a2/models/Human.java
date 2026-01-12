package a2.models;
public abstract class Human {

    protected String name;
    protected int age;
    protected boolean married;

    public Human(String name, int age, boolean married) {
        this.name = name;
        this.age = age;
        this.married = married;
    }

    public void sayHello() {
        System.out.println("Hello, my name is " + name);
    }

    public abstract void activity();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isMarried() {
        return married;
    }

    public void setMarried(boolean married) {
        this.married = married;
    }
}
