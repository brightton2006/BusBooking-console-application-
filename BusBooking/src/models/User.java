package models;

import abstractclass.Person;

public class User extends Person {
    private String password;
    private String role;

    public User(String username, String password, String role) {
        super(username);
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    @Override
    public void displayRole() {
        System.out.println("Role: " + role);
    }
}