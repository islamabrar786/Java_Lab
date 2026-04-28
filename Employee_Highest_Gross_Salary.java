import java.util.Scanner;

class Employee {
    int emp_no;
    String name, dept;
    double basic, DA, HRA, gross;

    Employee(int e, String n, String d, double b) {
        emp_no = e;
        name = n;
        dept = d;
        basic = b;

        DA = 0.1 * basic;
        HRA = 0.2 * basic;
        gross = basic + DA + HRA;
    }

    void display() {
        System.out.println(emp_no + " " + name + " " + dept + " " + gross);
    }
}

class EmployeeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee max = null;

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter emp_no, name, dept, basic:");
            Employee e = new Employee(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble());

            if (max == null || e.gross > max.gross) {
                max = e;
            }
        }

        System.out.println("Employee with highest salary:");
        max.display();
    }
}