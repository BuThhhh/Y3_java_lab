package Inheritance;

import java.time.LocalDate;

public class Staff extends Person{
    public String employeeId;
    public String department;
    public double salary;
    public LocalDate hireDate;

    public Staff() {
        this.employeeId = "168";
        this.department = "SE";
        this.salary = 1800;
        this.hireDate = LocalDate.now();

    }

    @Override
    public String toString() {
        return    "FirstName  :  "+firstName+
                "\nLastName   :  "+lastName+
                "\nEmployeeId :  "+employeeId+
                "\nDepartment :  "+department+
                "\nSalary     :  "+salary+
                "\nHireDate   :  "+hireDate;
    }
}
