class ParameterizedConstructor {
    int num;

    ParameterizedConstructor(int n) {
        num = n;
    }

    void display() {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        ParameterizedConstructor obj = new ParameterizedConstructor(10);
        obj.display();
    }
}