class Counter {
    static int cnt = 0;

    Counter() {
        cnt++;
    }

    static void displayCount() {
        System.out.println("Total objects created: " + cnt);
    }
}

class CounterDemo {
    public static void main(String[] args) {
        Counter obj1 = new Counter();
        Counter obj2 = new Counter();
        Counter obj3 = new Counter();

        Counter.displayCount();
    }
}