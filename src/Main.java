import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Engineer", 50000.00));

        people.add(new Student("Ringo", "Starr", 2.4));   // без стипендии
        people.add(new Student("Paul", "McCartney", 3.1)); // со стипендией

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.printf(
                    "%s earns %.2f tenge%n",
                    p.toString(),
                    p.getPaymentAmount()
            );
        }
    }
}

