interface Gross {
    double calculateGross();
}

class Employee {
    String name = "Amit";
    double basic = 20000;
}

class Salary extends Employee implements Gross {
    double DA = 0.1 * basic;
    double HRA = 0.2 * basic;

    public double calculateGross() {
        return basic + DA + HRA;
    }

    public static void main(String[] args) {
        Salary s = new Salary();
        System.out.println("Gross Salary: " + s.calculateGross());
    }
}