// File: Manager.java
public class Manager extends Person {
    private final String staffCode;

    public Manager(int id, String name, String email, String phone,
                   String username, String password,
                   String staffCode) {
        super(id, name, email, phone, username, password);
        this.staffCode = staffCode;
    }

    public String getStaffCode() {
        return staffCode;
    }

    @Override
    public Role getRole() {
        return Role.ADMIN;
    }

    @Override
    public String toString() {
        return "QL[" + staffCode + "] - " + name;
    }
}
