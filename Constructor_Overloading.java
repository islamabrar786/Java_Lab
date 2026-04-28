class ConstructorOverloading {
    int a, b;

    ConstructorOverloading() {
        a = 0;
        b = 0;
    }

    ConstructorOverloading(int x) {
        a = x;
        b = 0;
    }

    ConstructorOverloading(int x, int y) {
        a = x;
        b = y;
    }

    void display() {
        System.out.println("a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        ConstructorOverloading obj1 = new ConstructorOverloading();
        ConstructorOverloading obj2 = new ConstructorOverloading(5);
        ConstructorOverloading obj3 = new ConstructorOverloading(5, 10);

        obj1.display();
        obj2.display();
        obj3.display();
    }
}