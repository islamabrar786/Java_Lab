class AddNumbers {
    int a, b;

    AddNumbers(int x, int y) {
        a = x;
        b = y;
    }

    void add() {
        int sum = a + b;
        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {
        AddNumbers obj = new AddNumbers(10, 20);
        obj.add();
    }
}