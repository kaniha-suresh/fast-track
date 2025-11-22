import java.util.*;

class Person {
    private String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + " | Age: " + age);
    }
}

class Staff extends Person {
    private String role;

    Staff(String n, int a, String r) {
        super(n, a);
        this.role = r;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Role: " + role);
    }
}

class Visitor extends Person {
    private String purpose;

    Visitor(String n, int a, String p) {
        super(n, a);
        this.purpose = p;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Purpose of Visit: " + purpose);
    }
}

// Changed main class name here
public class HealthSystemApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> list = new ArrayList<>();
        int choice = 0;

        while (choice != 4) {
            try {
                System.out.println("\n1. Add Staff\n2. Add Visitor\n3. Show Records\n4. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Staff Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Role: ");
                    String role = sc.nextLine();
                    list.add(new Staff(name, age, role));
                } else if (choice == 2) {
                    System.out.print("Visitor Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Purpose: ");
                    String purpose = sc.nextLine();
                    list.add(new Visitor(name, age, purpose));
                } else if (choice == 3) {
                    if (list.isEmpty())
                        System.out.println("No records found.");
                    else
                        for (Person p : list) p.display();
                } else if (choice != 4)
                    System.out.println("Invalid choice!");
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter numbers only!");
                sc.nextLine();
            }
        }
        System.out.println("System Closed.");
    }
}