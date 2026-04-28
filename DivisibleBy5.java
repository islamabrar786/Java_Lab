class DivisibleBy5 {
    int num;

    DivisibleBy5(int n) {
        num = n;
    }

    void check() {
        if (num % 5 == 0)
            System.out.println("Divisible by 5");
        else
            System.out.println("Not divisible by 5");
    }

    public static void main(String[] args) {
        DivisibleBy5 obj = new DivisibleBy5(25);
        obj.check();
    }
}