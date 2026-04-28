// Swap Two Numbers (Using Two Objects)
class SwapNumbers {
    int num;

    SwapNumbers(int n) {
        num = n;
    }

    void swap(SwapNumbers obj) {
        int temp = num;
        num = obj.num;
        obj.num = temp;
    }

    void display() {
        System.out.println("Value: " + num);
    }

    public static void main(String[] args) {
        SwapNumbers obj1 = new SwapNumbers(5);
        SwapNumbers obj2 = new SwapNumbers(10);

        System.out.println("Before Swap:");
        obj1.display();
        obj2.display();

        obj1.swap(obj2);

        System.out.println("After Swap:");
        obj1.display();
        obj2.display();
    }
}