import java.util.Scanner;

class Tender {
    double cost;
    String company;

    // Method to accept data
    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Company Name: ");
        company = sc.nextLine();
        System.out.print("Enter Cost: ");
        cost = sc.nextDouble();
        sc.nextLine(); // clear buffer
    }

    public static void main(String[] args) {
        Tender t[] = new Tender[5];

        // Input
        for (int i = 0; i < 5; i++) {
            t[i] = new Tender();
            System.out.println("Enter details for Tender " + (i + 1));
            t[i].getData();
        }

        // Find minimum cost
        Tender min = t[0];
        for (int i = 1; i < 5; i++) {
            if (t[i].cost < min.cost) {
                min = t[i];
            }
        }

        // Output
        System.out.println("\nCompany with Minimum Cost:");
        System.out.println(min.company + " (Cost: " + min.cost + ")");
    }
}