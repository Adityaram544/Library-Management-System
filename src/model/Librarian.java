package model;

public class Librarian extends Person{

    private String employeeId;

    public Librarian() {

    }

    public Librarian(int id, String name, String phone, String email, String employeeId) {
        super(id, name, phone, email);
        this.employeeId = employeeId;
    }

    public Librarian(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "Librarian {" + "employeeId='" + employeeId + '\'' + '}';
    }
}
