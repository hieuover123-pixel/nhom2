// File: Student.java
public class Student extends Person {
    private final String studentCode;
    private final String faculty;

    public Student(int id, String name, String email, String phone,
                   String username, String password,
                   String studentCode, String faculty) {
        super(id, name, email, phone, username, password);
        this.studentCode = studentCode;
        this.faculty = faculty;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getFaculty() {
        return faculty;
    }

    @Override
    public Role getRole() {
        return Role.STUDENT;
    }

    @Override
    public String toString() {
        return "SV[" + studentCode + "] - " + name;
    }
}
