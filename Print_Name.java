class PrintName {
    String name;

    // Constructor
    PrintName(String n) {
        name = n;
    }

    void display() {
        System.out.println("My Name is: " + name);
    }

    public static void main(String[] args) {
        PrintName obj = new PrintName("Al Abrar Islam");
        obj.display();
    }
}