class TollBooth {
    int totalCars = 0;
    int unpaidCars = 0;
    int cash = 0;

    void payingCar() {
        totalCars++;
        cash += 50;
    }

    void nonPayingCar() {
        totalCars++;
        unpaidCars++;
    }

    void display() {
        System.out.println("Total cars: " + totalCars);
        System.out.println("Unpaid cars: " + unpaidCars);
        System.out.println("Total cash: Rs. " + cash);
    }
}

class TollDemo {
    public static void main(String[] args) {
        TollBooth t = new TollBooth();

        t.payingCar();
        t.payingCar();
        t.nonPayingCar();
        t.payingCar();

        t.display();
    }
}