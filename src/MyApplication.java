import models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MyApplication {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();

        people.add(new Employee("Alimzhan", "Iskakov", "CEO", 80000.00));
        people.add(new Employee("Rayimbek", "Kasymbek", "CTO", 50000.00));
        people.add(new Employee("Askhat", "Aubakirov", "COO", 20000.00));

        people.add(new Student("Azat", "Kabiden", 2.66));
        people.add(new Student("Alexander", "Sherstobitov", 3.80));
        people.add(new Student("Azamat", "Ivanov", 2.00));

        Collections.sort(people);

        printData(people);
        printSummary(people);
    }

    private static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(
                    Locale.US,
                    "%s earns %.2f tenge%n",
                    p.toString(),
                    p.getPaymentAmount()
            );
        }
    }

    private static void printSummary(List<Person> people) {
        int employees = 0;
        int students = 0;
        int stipendStudents = 0;
        double total = 0.0;
        Person top = null;
        double topMoney = -1.0;
        for (Person p : people) {
            double money = p.getPaymentAmount();
            total += money;
            if (p instanceof Employee) {
                employees++;
            }
            if (p instanceof Student) {
                students++;
                Student s = (Student) p;
                if (s.receivesStipend()) {
                    stipendStudents++;
                }
            }
            if (money > topMoney) {
                topMoney = money;
                top = p;
            }
        }
        System.out.println("Summary:");
        System.out.println("Total people: " + people.size());
        System.out.println("Employees: " + employees);
        System.out.println("Students: " + students);
        System.out.println("Students with stipend: " + stipendStudents);
        System.out.printf(Locale.US, "Total payouts: %.2f tenge%n", total);
        if (top != null) {
            System.out.printf(Locale.US, "Top earner: %s (%.2f tenge)%n", top.toString(), topMoney);
        }
    }
}
