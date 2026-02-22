package Logic;

import java.io.Serializable;

/**
 * Represents an employee in the HR system.
 *
 * @author 202302052
 */
public class Employee implements Serializable {

    private static int nextId = 1;
    private int Emid;
    private String firstName;
    private String lastName;
    private char gender;
    private String address;
    private int salaryScale;
    private int departmentId;

    public Employee(String firstName, String lastName, char gender, String address, int salaryScale, int departmentId) {
        this.Emid = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.address = address;
        this.salaryScale = salaryScale;
        this.departmentId = departmentId;
    }
// methods to read employee

    public int getEmdId() {
        return Emid;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public char getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public int getSalaryScale() {
        return salaryScale;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

// method to update employee
    public void setEmpId(int Emid) {
        this.Emid = Emid;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void setSalaryScale(int salaryScale) {
        this.salaryScale = salaryScale;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

}
