package abstractclass;

public abstract class Person {
    protected String username;

    public Person(String username) {
        this.username = username;
    }

    public abstract void displayRole();
}