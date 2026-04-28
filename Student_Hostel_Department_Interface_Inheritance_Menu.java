import java.util.Scanner;

interface Department {
    String deptName = "CSE";
    String deptHead = "Dr. Sharma";

    void printDept();
}

class Hostel {
    String hostelName, hostelLocation;
    int numberOfRooms;

    void getHostel() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hostel Name: ");
        hostelName = sc.next();
        System.out.print("Location: ");
        hostelLocation = sc.next();
        System.out.print("No. of Rooms: ");
        numberOfRooms = sc.nextInt();
    }

    void printHostel() {
        System.out.println(hostelName + " " + hostelLocation + " " + numberOfRooms);
    }
}

class Student extends Hostel implements Department {
    String studentName, regdNo, electiveSubject;
    double avgMarks;

    void getData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        studentName = sc.next();
        System.out.print("Reg No: ");
        regdNo = sc.next();
        System.out.print("Subject: ");
        electiveSubject = sc.next();
        System.out.print("Marks: ");
        avgMarks = sc.nextDouble();

        getHostel();
    }

    void printData() {
        System.out.println(studentName + " " + regdNo + " " + electiveSubject + " " + avgMarks);
        printHostel();
        printDept();
    }

    public void printDept() {
        System.out.println("Dept: " + deptName + ", Head: " + deptHead);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        while (true) {
            System.out.println("1.Admit 2.Migrate 3.Display 4.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    s.getData();
                    break;

                case 2:
                    System.out.print("Enter Reg No: ");
                    String r = sc.next();
                    if (r.equals(s.regdNo))
                        System.out.println("Student Migrated");
                    else
                        System.out.println("Not Found");
                    break;

                case 3:
                    s.printData();
                    break;

                case 4:
                    return;
            }
        }
    }
}