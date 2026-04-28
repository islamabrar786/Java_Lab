// Book Shop (10 Books – Highest Price)
class Books {
    String author, title, publisher;
    double price;

    Books(String a, String t, double p, String pub) {
        author = a;
        title = t;
        price = p;
        publisher = pub;
    }
}

class BookShop {
    public static void main(String[] args) {
        Books b[] = {
            new Books("A1","Book1",200,"P1"),
            new Books("A2","Book2",500,"P2"),
            new Books("A3","Book3",300,"P3"),
            new Books("A4","Book4",800,"P4"),
            new Books("A5","Book5",150,"P5"),
            new Books("A6","Book6",450,"P6"),
            new Books("A7","Book7",600,"P7"),
            new Books("A8","Book8",700,"P8"),
            new Books("A9","Book9",250,"P9"),
            new Books("A10","Book10",900,"P10")
        };

        Books max = b[0];

        for (int i = 1; i < b.length; i++) {
            if (b[i].price > max.price) {
                max = b[i];
            }
        }

        System.out.println("Highest Price Book: " + max.title);
    }
}