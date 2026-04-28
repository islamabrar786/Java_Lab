
// Write a java program to demonstrate inner class.

class Parent { //Outer Class contains parental properties
    void show() {
        System.out.println("\nThis is parent class.\n");
    }
}

class Child extends Parent { // Child class Inherits the Parent Class and is an inner class .
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
 }
