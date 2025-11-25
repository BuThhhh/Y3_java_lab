package Inheritance;

import java.time.LocalDate;

public class Main {
    public static final String RED = "\u001b[31m";
    public static final String RESET = "\u001B[0m";
    public static void main(String[] args) {

        Person person = new Person();
        System.out.println(RED+"==========> Person <=========="+RESET);
        System.out.println(person.toString());

        Staff staff = new Staff();
        System.out.println(RED+"\n==========> Staff <=========="+RESET);
        System.out.println(staff.toString());

        Teacher teacher = new Teacher();
        System.out.println(RED+"\n==========>Teacher <=========="+RESET);
        System.out.println(teacher.toString());

        Administrator administrator = new Administrator();
        System.out.println(RED+"\n==========> Administrator <=========="+RESET);
        System.out.println(administrator.toString());

        Student student = new Student();
        System.out.println(RED+"\n==========>Student <=========="+RESET);
        System.out.println(student.toString());
    }
}