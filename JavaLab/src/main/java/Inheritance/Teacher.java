package Inheritance;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends Staff{
    public List<String> subjectTaught;
    public String homeRoomClass;
    public int yearOfExperience;


    public Teacher(){
        this.subjectTaught = new ArrayList<>(List.of("Mathematics","Physics","Chemistry"));
        this.homeRoomClass = "3A";
        this.yearOfExperience = 5;
    }

    @Override
    public String toString() {
        return    "FirstName        :  "+firstName+
                "\nEmployeeId       :  "+employeeId+
                "\nSubjectTaught    :  "+subjectTaught+
                "\nHomeRoomClass    :  "+homeRoomClass+
                "\nYearOfExperience :  "+yearOfExperience;
    }
}
