package Encapsulation;
import java.time.LocalDate;

public class Employee {

    // ========================
    // 🔐 Private Fields
    // ========================
    private int id;
    private String lastName;
    private String firstName;
    private String gender;
    private LocalDate dateOfBirth;
    private String address;
    private String position;
    private double salary;

    public Employee() {}

    public Employee(int id, String lastName, String firstName, String gender,
                    LocalDate dateOfBirth, String address, String position, double salary) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.position = position;
        this.salary = salary;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }


    public void increaseSalary(double amount) {
        if (amount > 0) {
            this.salary += amount;
        } else {
            System.out.println(" Increase amount must be positive!");
        }
    }


    @Override
    public String toString() {
        return  "Employee ID: " + id +
                "\nName: " + firstName + " " + lastName +
                "\nGender: " + gender +
                "\nDate of Birth: " + dateOfBirth +
                "\nAddress: " + address +
                "\nPosition: " + position +
                "\nSalary: $" + salary;
    }
}
