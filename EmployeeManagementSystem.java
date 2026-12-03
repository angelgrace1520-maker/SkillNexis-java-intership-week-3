import java.io.*;
import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> list = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display Employee");
            System.out.println("3. Save Employee");
            System.out.println("4. Load Employee");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        try {
                            System.out.print("Enter ID: ");
                            int id = Integer.parseInt(sc.nextLine());

                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Department: ");
                            String dept = sc.nextLine();

                            System.out.print("Enter Salary: ");
                            double salary = Double.parseDouble(sc.nextLine());

                            if (id <= 0 || salary < 0 ||
                                name.trim().isEmpty() || dept.trim().isEmpty()) {
                                throw new IllegalArgumentException();
                            }

                            list.add(new Employee(id, name, dept, salary));
                            System.out.println("Employee Added!");

                        } catch (NumberFormatException e) {
                            System.out.println("Enter valid numbers!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid employee details!");
                        }
                        break;

                    case 2:
                        for (Employee e : list) {
                            System.out.println(e.id + " " + e.name + " "
                                    + e.department + " " + e.salary);
                        }
                        if (list.isEmpty()) {
                            System.out.println("No employees found.");
                        }
                        break;

                    case 3:
                        try {
                            BufferedWriter bw = new BufferedWriter(
                                new FileWriter("employees.txt"));

                            for (Employee e : list) {
                                bw.write(e.id + "," + e.name + ","
                                        + e.department + "," + e.salary);
                                bw.newLine();
                            }

                            bw.close();
                            System.out.println("Data Saved!");

                        } catch (IOException e) {
                            System.out.println("File error!");
                        }
                        break;

                    case 4:
                        try {
                            list.clear();

                            BufferedReader br = new BufferedReader(
                                new FileReader("employees.txt"));

                            String line;

                            while ((line = br.readLine()) != null) {
                                String[] data = line.split(",");

                                list.add(new Employee(
                                    Integer.parseInt(data[0]),
                                    data[1],
                                    data[2],
                                    Double.parseDouble(data[3])
                                ));
                            }

                            br.close();
                            System.out.println("Data Loaded!");

                        } catch (IOException | NumberFormatException e) {
                            System.out.println("Unable to load file!");
                        }
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}