package Inheritance;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person{
    public String studentId;
    public int grade;
    public double gpa;
    public List<String> enrollCourse;

    public Student(){
        this.studentId="192";
        this.grade=12;
        this.gpa=3.9;
        this.enrollCourse = new ArrayList<>(List.of("Python","PHP","Java"));
    }

    @Override
    public String toString() {
        return   "FirstName   :  "+firstName+
                "\nLastName    :  "+lastName+
                "\nDateOfBirth :  "+dateOfBirth+
                "\nAddress     :  "+address+
                "\nEmail       :  "+email+
                "\nStudentId   :  "+studentId+
                "\nGrade       :  "+grade +
                "\nGPA         :  "+gpa +
                "\nEnrollCourse:  "+enrollCourse;
    }
}
