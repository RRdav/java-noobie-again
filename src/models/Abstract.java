package models;

public class Abstract {
    public String name;

    public Abstract(String name) {
        this.name = name;
    }

    public void print(){
        System.out.println("This is " + name);
    }

    public void sharedMethod() {
        System.out.println("This is a shared method in the abstract class.");
    }
}
