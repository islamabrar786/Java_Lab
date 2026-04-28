// Interface
interface Exam {
    double percent_cal();
}

// Student Class
class Student {
    String name;
    int roll_no;
    double marks1, marks2;

    Student(String n, int r, double m1, double m2) {
        name = n;
        roll_no = r;
        marks1 = m1;
        marks2 = m2;
    }

    void show() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll_no);
        System.out.println("Marks1: " + marks1);
        System.out.println("Marks2: " + marks2);
    }
}

// Result Class (inherits Student + implements Exam)
class Result extends Student implements Exam {
    double per;

    Result(String n, int r, double m1, double m2) {
        super(n, r, m1, m2);
    }

    public double percent_cal() {
        per = (marks1 + marks2) / 2;
        return per;
    }

    void display() {
        show();
        System.out.println("Percentage: " + percent_cal());
    }

    public static void main(String[] args) {
        Result obj = new Result("Abrar", 101, 85, 90);
        obj.display();
    }
}