package Inheritance;


import java.time.LocalDate;

public class Person {
    public String firstName;
    public String lastName;
    public LocalDate dateOfBirth;
    public String address;
    public String email;

    public Person(){
       this.firstName="Buth";
       this.lastName="Tang";
       this.dateOfBirth=LocalDate.of(1999,10,10);
       this.address="BTB";
       this.email="Buth@gmail.com";

    }

    @Override
    public String toString() {
        return    "FirstName   :  "+firstName+
                "\nLastName    :  "+lastName+
                "\nDateOfBirth :  "+dateOfBirth+
                "\nAddress     :  "+address+
                "\nEmail       :  "+email;
    }
}
