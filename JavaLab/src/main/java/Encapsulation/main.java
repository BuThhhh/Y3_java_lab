package Encapsulation;
import java.time.LocalDate;

public class main {
    public static void main(String[] args) {

        Employee emp = new Employee(
                1,
                "Buth",
                "Tang",
                "Male",
                LocalDate.of(2005, 2, 5),
                "Battambang",
                "Barista",
                800.00);

        System.out.println("=== Employee Information ===");
        System.out.println(emp);

        emp.increaseSalary(250);
        System.out.println("\nSalary increased by $150!");

        System.out.println("\n=== Updated Employee Information ===");
        System.out.println(emp);

    }
}
