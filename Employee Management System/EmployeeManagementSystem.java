public class EmployeeManagementSystem {
    public static void main(String[] args) {

        Employee e1 = new Manager("Rahul", 101, 80000, 5);
        Employee e2 = new Developer("Ankit", 102, 60000, "Java");
        Employee e3 = new Intern("Priya", 103, 20000, 6);

        e1.displayDetails();
        System.out.println();

        e2.displayDetails();
        System.out.println();

        e3.displayDetails();
    }
}