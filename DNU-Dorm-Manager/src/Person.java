// File: Person.java
public abstract class Person {
    protected final int id;
    protected final String name;
    protected final String email;
    protected final String phone;
    protected final String username;
    protected String password;

    public Person(int id, String name, String email, String phone, String username, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    public boolean checkLogin(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public abstract Role getRole();
}
