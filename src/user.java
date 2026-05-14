package javacase;

public class user {
    int id;
    String name;

    public user(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
    }

    public void showRole() {
        System.out.println("Generic User");
    }
    
}
