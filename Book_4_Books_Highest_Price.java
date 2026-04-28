class Book {
    String author, title, publisher;
    double price;

    Book(String a, String t, double p, String pub) {
        author = a;
        title = t;
        price = p;
        publisher = pub;
    }
}

class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book("A","Java",500,"P1");
        Book b2 = new Book("B","C++",700,"P2");
        Book b3 = new Book("C","Python",650,"P3");
        Book b4 = new Book("D","AI",900,"P4");

        Book max = b1;

        if (b2.price > max.price) max = b2;
        if (b3.price > max.price) max = b3;
        if (b4.price > max.price) max = b4;

        System.out.println("Highest Price Book: " + max.title);
    }
}