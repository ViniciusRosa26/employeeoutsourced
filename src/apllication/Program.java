package apllication;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        System.out.println("Enter the number of employees: ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {


            System.out.println("Employee " + (i + 1) + "# Data ");

            System.out.print("Outsourced? (Y/n): ");
            char ch = sc.next().charAt(0);

            System.out.print("Name: ");

            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Hours: ");
            int hours = sc.nextInt();

            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();

            if (ch == 'Y' || ch == 'y') {
                System.out.print("Addiotional charge: ");
                double addCharge = sc.nextDouble();


                Employee emp = new OutsourcedEmployee(hours, name, valuePerHour, addCharge);

                list.add(emp);
            } else {

                Employee emp = new Employee(hours, name, valuePerHour);
                list.add(emp);
            }
            System.out.println();

            System.out.println("PAYMENTS");

        }

        for (Employee emp : list) {

            System.out.println(emp.getName() + "  - $" + String.format("%.2f" , emp.payment()));

        } sc.close();
    }
}
