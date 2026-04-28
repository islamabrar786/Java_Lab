import java.util.Scanner;

class Item {
    int code;
    double price;

    // Method to accept data
    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Item Code: ");
        code = sc.nextInt();
        System.out.print("Enter Item Price: ");
        price = sc.nextDouble();
    }

    // Method to display data
    void display() {
        System.out.println(code + "\t\t" + price);
    }

    public static void main(String[] args) {
        Item items[] = new Item[5];
        double total = 0;

        // Create objects and take input
        for (int i = 0; i < 5; i++) {
            items[i] = new Item();
            System.out.println("Enter details for Item " + (i + 1));
            items[i].getData();
        }

        // Display data
        System.out.println("\nCode\t\tPrice");
        for (int i = 0; i < 5; i++) {
            items[i].display();
            total += items[i].price;
        }

        // Total price
        System.out.println("\nTotal Price = " + total);
    }
}